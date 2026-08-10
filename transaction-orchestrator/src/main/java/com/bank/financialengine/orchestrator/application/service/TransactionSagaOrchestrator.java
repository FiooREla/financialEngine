package com.bank.financialengine.orchestrator.application.service;

import com.bank.financialengine.ledger.*;
import com.bank.financialengine.orchestrator.domain.model.SagaState;
import com.bank.financialengine.orchestrator.domain.model.Transaction;
import com.bank.financialengine.orchestrator.domain.model.TransactionEvent;
import com.bank.financialengine.orchestrator.infrastructure.adapter.grpc.LedgerGrpcClient;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class TransactionSagaOrchestrator {

    @Inject
    LedgerGrpcClient ledgerGrpcClient;

    @Inject
    EventBroadcaster eventBroadcaster;

    // Local in-memory state machine storage (for simplicity)
    private final Map<String, Transaction> transactionStore = new ConcurrentHashMap<>();

    public Uni<Transaction> processTransaction(Transaction transaction) {
        transactionStore.put(transaction.getId(), transaction);
        updateState(transaction, SagaState.PENDING, "Starting Saga");

        ReserveRequest reserveReq = ReserveRequest.newBuilder()
                .setTransactionId(transaction.getId())
                .setSourceAccountId(transaction.getSourceAccountId())
                .setAmount(Money.newBuilder().setAmountCents(transaction.getAmountCents()).build())
                .build();

        return ledgerGrpcClient.reserveFunds(reserveReq)
                .onItem().transformToUni(reserveRes -> {
                    if (reserveRes.getSuccess()) {
                        updateState(transaction, SagaState.RESERVED, "Funds Reserved");
                        return proceedToConfirm(transaction);
                    } else {
                        updateState(transaction, SagaState.FAILED, "Reservation Failed: " + reserveRes.getMessage());
                        return Uni.createFrom().item(transaction);
                    }
                })
                .onFailure().recoverWithUni(throwable -> {
                    updateState(transaction, SagaState.FAILED, "Reservation Error: " + throwable.getMessage());
                    return Uni.createFrom().item(transaction);
                });
    }

    private Uni<Transaction> proceedToConfirm(Transaction transaction) {
        ConfirmRequest confirmReq = ConfirmRequest.newBuilder()
                .setTransactionId(transaction.getId())
                .setSourceAccountId(transaction.getSourceAccountId())
                .setDestinationAccountId(transaction.getDestinationAccountId())
                .setAmount(Money.newBuilder().setAmountCents(transaction.getAmountCents()).build())
                .build();

        return ledgerGrpcClient.confirmTransaction(confirmReq)
                .onItem().transformToUni(confirmRes -> {
                    if (confirmRes.getSuccess()) {
                        updateState(transaction, SagaState.COMPLETED, "Transaction Confirmed and Completed");
                        return Uni.createFrom().item(transaction);
                    } else {
                        updateState(transaction, SagaState.COMPENSATING, "Confirmation Failed: " + confirmRes.getMessage());
                        return triggerCompensation(transaction);
                    }
                })
                .onFailure().recoverWithUni(throwable -> {
                    updateState(transaction, SagaState.COMPENSATING, "Confirmation Error: " + throwable.getMessage());
                    return triggerCompensation(transaction);
                });
    }

    private Uni<Transaction> triggerCompensation(Transaction transaction) {
        CompensateRequest compReq = CompensateRequest.newBuilder()
                .setTransactionId(transaction.getId())
                .setSourceAccountId(transaction.getSourceAccountId())
                .build();

        return ledgerGrpcClient.compensateTransaction(compReq)
                .onItem().transformToUni(compRes -> {
                    if (compRes.getSuccess()) {
                        updateState(transaction, SagaState.CANCELLED_COMPENSATED, "Transaction Cancelled & Compensated");
                    } else {
                        updateState(transaction, SagaState.FAILED, "Compensation Failed (Requires Manual Intervention)");
                    }
                    return Uni.createFrom().item(transaction);
                })
                .onFailure().recoverWithUni(throwable -> {
                    updateState(transaction, SagaState.FAILED, "Compensation Error: " + throwable.getMessage());
                    return Uni.createFrom().item(transaction);
                });
    }

    private void updateState(Transaction transaction, SagaState newState, String message) {
        transaction.setState(newState);
        eventBroadcaster.broadcast(new TransactionEvent(transaction.getId(), newState, message));
    }

    public Transaction getTransaction(String id) {
        return transactionStore.get(id);
    }
}
