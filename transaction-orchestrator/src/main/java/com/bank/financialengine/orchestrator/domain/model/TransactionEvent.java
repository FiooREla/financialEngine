package com.bank.financialengine.orchestrator.domain.model;

import java.time.Instant;

public class TransactionEvent {
    private String transactionId;
    private SagaState state;
    private Instant timestamp;
    private String message;

    public TransactionEvent() {
    }

    public TransactionEvent(String transactionId, SagaState state, String message) {
        this.transactionId = transactionId;
        this.state = state;
        this.timestamp = Instant.now();
        this.message = message;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public SagaState getState() {
        return state;
    }

    public void setState(SagaState state) {
        this.state = state;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
