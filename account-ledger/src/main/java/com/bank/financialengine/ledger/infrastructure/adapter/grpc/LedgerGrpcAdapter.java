package com.bank.financialengine.ledger.infrastructure.adapter.grpc;

import com.bank.financialengine.ledger.*;
import com.bank.financialengine.ledger.application.service.LedgerApplicationService;
import com.bank.financialengine.ledger.domain.exception.AccountNotFoundException;
import com.bank.financialengine.ledger.domain.exception.DuplicateTransactionException;
import com.bank.financialengine.ledger.domain.exception.InsufficientFundsException;
import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;

@GrpcService
public class LedgerGrpcAdapter implements LedgerService {

    @Inject
    LedgerApplicationService ledgerApplicationService;

    @Override
    public Uni<ReserveResponse> reserveFunds(ReserveRequest request) {
        return ledgerApplicationService.reserveFunds(
                        request.getTransactionId(),
                        request.getSourceAccountId(),
                        request.getAmount().getAmountCents())
                .map(record -> ReserveResponse.newBuilder()
                        .setSuccess(true)
                        .setTransactionId(record.getTransactionId())
                        .setStatus(record.getStatus())
                        .setMessage("Reservation successful")
                        .build())
                .onFailure().recoverWithItem(this::handleReserveFailure);
    }

    @Override
    public Uni<ConfirmResponse> confirmTransaction(ConfirmRequest request) {
        return ledgerApplicationService.confirmTransaction(
                        request.getTransactionId(),
                        request.getSourceAccountId(),
                        request.getDestinationAccountId(),
                        request.getAmount().getAmountCents())
                .map(record -> ConfirmResponse.newBuilder()
                        .setSuccess(true)
                        .setTransactionId(record.getTransactionId())
                        .setStatus(record.getStatus())
                        .setMessage("Confirmation successful")
                        .build())
                .onFailure().recoverWithItem(this::handleConfirmFailure);
    }

    @Override
    public Uni<CompensateResponse> compensateTransaction(CompensateRequest request) {
        return ledgerApplicationService.compensateTransaction(
                        request.getTransactionId(),
                        request.getSourceAccountId())
                .map(record -> CompensateResponse.newBuilder()
                        .setSuccess(true)
                        .setTransactionId(record.getTransactionId())
                        .setStatus(record.getStatus())
                        .setMessage("Compensation successful")
                        .build())
                .onFailure().recoverWithItem(this::handleCompensateFailure);
    }

    private ReserveResponse handleReserveFailure(Throwable throwable) {
        LedgerErrorCode errorCode = mapExceptionToErrorCode(throwable);
        return ReserveResponse.newBuilder()
                .setSuccess(false)
                .setErrorCode(errorCode)
                .setMessage(throwable.getMessage() != null ? throwable.getMessage() : "Unknown error")
                .build();
    }

    private ConfirmResponse handleConfirmFailure(Throwable throwable) {
        LedgerErrorCode errorCode = mapExceptionToErrorCode(throwable);
        return ConfirmResponse.newBuilder()
                .setSuccess(false)
                .setErrorCode(errorCode)
                .setMessage(throwable.getMessage() != null ? throwable.getMessage() : "Unknown error")
                .build();
    }

    private CompensateResponse handleCompensateFailure(Throwable throwable) {
        LedgerErrorCode errorCode = mapExceptionToErrorCode(throwable);
        return CompensateResponse.newBuilder()
                .setSuccess(false)
                .setErrorCode(errorCode)
                .setMessage(throwable.getMessage() != null ? throwable.getMessage() : "Unknown error")
                .build();
    }

    private LedgerErrorCode mapExceptionToErrorCode(Throwable throwable) {
        if (throwable instanceof AccountNotFoundException) {
            return LedgerErrorCode.ACCOUNT_NOT_FOUND;
        } else if (throwable instanceof InsufficientFundsException) {
            return LedgerErrorCode.INSUFFICIENT_FUNDS;
        } else if (throwable instanceof DuplicateTransactionException) {
            return LedgerErrorCode.DUPLICATE_TRANSACTION;
        } else if ("SIMULATED_FAILURE".equals(throwable.getMessage())) {
            return LedgerErrorCode.SIMULATED_FAILURE;
        } else {
            return LedgerErrorCode.SYSTEM_ERROR;
        }
    }
}
