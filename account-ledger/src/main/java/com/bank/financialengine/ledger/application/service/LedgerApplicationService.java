package com.bank.financialengine.ledger.application.service;

import com.bank.financialengine.ledger.domain.exception.AccountNotFoundException;
import com.bank.financialengine.ledger.domain.exception.DuplicateTransactionException;
import com.bank.financialengine.ledger.domain.exception.InsufficientFundsException;
import com.bank.financialengine.ledger.domain.model.Account;
import com.bank.financialengine.ledger.domain.model.TransactionalRecord;
import com.bank.financialengine.ledger.domain.repository.AccountRepository;
import com.bank.financialengine.ledger.domain.repository.TransactionalRecordRepository;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Random;

@ApplicationScoped
public class LedgerApplicationService {

    public static final String STATUS_RESERVED = "STATUS_RESERVED";
    public static final String STATUS_CONFIRMED = "STATUS_CONFIRMED";
    public static final String STATUS_COMPENSATED = "STATUS_COMPENSATED";

    @Inject
    AccountRepository accountRepository;

    @Inject
    TransactionalRecordRepository recordRepository;

    @ConfigProperty(name = "ledger.simulation.failure-probability", defaultValue = "0.0")
    double failureProbability;

    private final Random random = new Random();

    @WithTransaction
    public Uni<TransactionalRecord> reserveFunds(String transactionId, String sourceAccountId, long amountCents) {
        return recordRepository.findById(transactionId)
                .onItem().transformToUni(existingRecord -> {
                    if (existingRecord != null) {
                        if (STATUS_RESERVED.equals(existingRecord.getStatus())) {
                            return Uni.createFrom().item(existingRecord);
                        } else {
                            return Uni.createFrom().failure(new DuplicateTransactionException("Transaction ID already processed with status: " + existingRecord.getStatus()));
                        }
                    }

                    return accountRepository.findById(sourceAccountId)
                            .onItem().ifNull().failWith(() -> new AccountNotFoundException("Source account not found: " + sourceAccountId))
                            .onItem().transformToUni(account -> {
                                if (account.getAvailableBalanceCents() < amountCents) {
                                    return Uni.createFrom().failure(new InsufficientFundsException("Insufficient funds for account: " + sourceAccountId));
                                }

                                account.setAvailableBalanceCents(account.getAvailableBalanceCents() - amountCents);
                                account.setReservedBalanceCents(account.getReservedBalanceCents() + amountCents);

                                TransactionalRecord record = new TransactionalRecord(transactionId, STATUS_RESERVED, amountCents);
                                return recordRepository.persist(record).replaceWith(record);
                            });
                });
    }

    @WithTransaction
    public Uni<TransactionalRecord> confirmTransaction(String transactionId, String sourceAccountId, String destinationAccountId, long amountCents) {
        if (random.nextDouble() < failureProbability) {
            return Uni.createFrom().failure(new RuntimeException("SIMULATED_FAILURE"));
        }

        return recordRepository.findById(transactionId)
                .onItem().transformToUni(record -> {
                    if (record == null) {
                        return Uni.createFrom().failure(new IllegalStateException("No prior reservation found for transaction ID: " + transactionId));
                    }
                    if (STATUS_CONFIRMED.equals(record.getStatus())) {
                        return Uni.createFrom().item(record);
                    }
                    if (!STATUS_RESERVED.equals(record.getStatus())) {
                        return Uni.createFrom().failure(new IllegalStateException("Transaction is not in reserved state: " + record.getStatus()));
                    }

                    return accountRepository.findById(sourceAccountId)
                            .onItem().ifNull().failWith(() -> new AccountNotFoundException("Source account not found: " + sourceAccountId))
                            .onItem().transformToUni(sourceAcc -> {
                                sourceAcc.setReservedBalanceCents(sourceAcc.getReservedBalanceCents() - amountCents);
                                
                                return accountRepository.findById(destinationAccountId)
                                        .onItem().ifNull().failWith(() -> new AccountNotFoundException("Destination account not found: " + destinationAccountId))
                                        .onItem().transformToUni(destAcc -> {
                                            destAcc.setAvailableBalanceCents(destAcc.getAvailableBalanceCents() + amountCents);
                                            record.setStatus(STATUS_CONFIRMED);
                                            return Uni.createFrom().item(record);
                                        });
                            });
                });
    }

    @WithTransaction
    public Uni<TransactionalRecord> compensateTransaction(String transactionId, String sourceAccountId) {
        return recordRepository.findById(transactionId)
                .onItem().transformToUni(record -> {
                    if (record == null) {
                        return Uni.createFrom().item(new TransactionalRecord(transactionId, STATUS_COMPENSATED, 0L));
                    }
                    if (STATUS_COMPENSATED.equals(record.getStatus())) {
                        return Uni.createFrom().item(record);
                    }
                    if (!STATUS_RESERVED.equals(record.getStatus())) {
                        return Uni.createFrom().failure(new IllegalStateException("Transaction cannot be compensated from status: " + record.getStatus()));
                    }

                    return accountRepository.findById(sourceAccountId)
                            .onItem().ifNull().failWith(() -> new AccountNotFoundException("Source account not found: " + sourceAccountId))
                            .onItem().transformToUni(sourceAcc -> {
                                sourceAcc.setReservedBalanceCents(sourceAcc.getReservedBalanceCents() - record.getAmountCents());
                                sourceAcc.setAvailableBalanceCents(sourceAcc.getAvailableBalanceCents() + record.getAmountCents());
                                record.setStatus(STATUS_COMPENSATED);
                                return Uni.createFrom().item(record);
                            });
                });
    }
}
