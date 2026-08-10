package com.bank.financialengine.orchestrator.infrastructure.adapter.grpc;

import com.bank.financialengine.ledger.*;
import io.quarkus.grpc.GrpcClient;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.faulttolerance.*;

import java.time.temporal.ChronoUnit;

@ApplicationScoped
public class LedgerGrpcClient {

    @GrpcClient("ledger")
    LedgerService ledgerService;

    @Timeout(value = 1500, unit = ChronoUnit.MILLIS)
    @Retry(maxRetries = 3, retryOn = {Exception.class}, abortOn = {IllegalArgumentException.class})
    @CircuitBreaker(requestVolumeThreshold = 10, failureRatio = 0.5, delay = 5000)
    @Bulkhead(value = 50, waitingTaskQueue = 100)
    @Fallback(fallbackMethod = "fallbackReserve")
    public Uni<ReserveResponse> reserveFunds(ReserveRequest request) {
        return ledgerService.reserveFunds(request);
    }

    @Timeout(value = 1500, unit = ChronoUnit.MILLIS)
    @Retry(maxRetries = 3)
    @CircuitBreaker(requestVolumeThreshold = 10, failureRatio = 0.5, delay = 5000)
    @Bulkhead(value = 50, waitingTaskQueue = 100)
    @Fallback(fallbackMethod = "fallbackConfirm")
    public Uni<ConfirmResponse> confirmTransaction(ConfirmRequest request) {
        return ledgerService.confirmTransaction(request);
    }

    @Timeout(value = 1500, unit = ChronoUnit.MILLIS)
    @Retry(maxRetries = 5)
    @CircuitBreaker(requestVolumeThreshold = 10, failureRatio = 0.5, delay = 5000)
    @Bulkhead(value = 50, waitingTaskQueue = 100)
    @Fallback(fallbackMethod = "fallbackCompensate")
    public Uni<CompensateResponse> compensateTransaction(CompensateRequest request) {
        return ledgerService.compensateTransaction(request);
    }
    public Uni<ReserveResponse> fallbackReserve(ReserveRequest request, Throwable t) {
        System.err.println("[Dead Letter Log] Fallback Reserve for Tx: " + request.getTransactionId() + ". Error: " + t.getMessage());
        return Uni.createFrom().item(ReserveResponse.newBuilder()
                .setSuccess(false)
                .setErrorCode(LedgerErrorCode.SYSTEM_ERROR)
                .setMessage("Fallback triggered due to: " + t.getMessage())
                .build());
    }

    public Uni<ConfirmResponse> fallbackConfirm(ConfirmRequest request, Throwable t) {
        System.err.println("[Dead Letter Log] Fallback Confirm for Tx: " + request.getTransactionId() + ". Error: " + t.getMessage());
        return Uni.createFrom().item(ConfirmResponse.newBuilder()
                .setSuccess(false)
                .setErrorCode(LedgerErrorCode.SYSTEM_ERROR)
                .setMessage("Fallback triggered due to: " + t.getMessage())
                .build());
    }

    public Uni<CompensateResponse> fallbackCompensate(CompensateRequest request, Throwable t) {
        System.err.println("[Dead Letter Log] Fallback Compensate for Tx: " + request.getTransactionId() + ". Error: " + t.getMessage());
        return Uni.createFrom().item(CompensateResponse.newBuilder()
                .setSuccess(false)
                .setErrorCode(LedgerErrorCode.SYSTEM_ERROR)
                .setMessage("Fallback triggered due to: " + t.getMessage())
                .build());
    }
}
