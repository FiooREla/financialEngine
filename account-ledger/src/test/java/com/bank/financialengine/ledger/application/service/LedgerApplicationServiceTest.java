package com.bank.financialengine.ledger.application.service;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.InjectMock;
import com.bank.financialengine.ledger.domain.repository.AccountRepository;
import com.bank.financialengine.ledger.domain.repository.TransactionalRecordRepository;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class LedgerApplicationServiceTest {

    @Inject
    LedgerApplicationService ledgerApplicationService;

    @InjectMock
    AccountRepository accountRepository;

    @InjectMock
    TransactionalRecordRepository recordRepository;

    @Test
    public void testReserveFundsSuccess() {
        // TODO: Implementar test unitario en la fase final
    }

    @Test
    public void testConfirmTransactionSuccess() {
        // TODO: Implementar test unitario en la fase final
    }

    @Test
    public void testCompensateTransactionSuccess() {
        // TODO: Implementar test unitario en la fase final
    }
}
