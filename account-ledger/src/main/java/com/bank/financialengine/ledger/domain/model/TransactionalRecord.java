package com.bank.financialengine.ledger.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "transactional_record")
public class TransactionalRecord {

    @Id
    private String transactionId;
    
    private String status;
    private long amountCents;
    private Instant createdAt;

    public TransactionalRecord() {
    }

    public TransactionalRecord(String transactionId, String status, long amountCents) {
        this.transactionId = transactionId;
        this.status = status;
        this.amountCents = amountCents;
        this.createdAt = Instant.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getAmountCents() {
        return amountCents;
    }

    public void setAmountCents(long amountCents) {
        this.amountCents = amountCents;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
