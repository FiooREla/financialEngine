package com.bank.financialengine.orchestrator.domain.model;

public enum SagaState {
    PENDING,
    RESERVED,
    CONFIRMED,
    COMPLETED,
    COMPENSATING,
    CANCELLED_COMPENSATED,
    FAILED
}
