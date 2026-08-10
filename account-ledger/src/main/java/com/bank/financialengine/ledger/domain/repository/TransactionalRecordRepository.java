package com.bank.financialengine.ledger.domain.repository;

import com.bank.financialengine.ledger.domain.model.TransactionalRecord;
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TransactionalRecordRepository implements PanacheRepositoryBase<TransactionalRecord, String> {
}
