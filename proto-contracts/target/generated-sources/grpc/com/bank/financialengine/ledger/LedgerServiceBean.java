package com.bank.financialengine.ledger;

import io.grpc.BindableService;
import io.quarkus.grpc.GrpcService;
import io.quarkus.grpc.MutinyBean;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ledger.proto")
public class LedgerServiceBean extends MutinyLedgerServiceGrpc.LedgerServiceImplBase implements BindableService, MutinyBean {

    private final LedgerService delegate;

    LedgerServiceBean(@GrpcService LedgerService delegate) {
        this.delegate = delegate;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ReserveResponse> reserveFunds(com.bank.financialengine.ledger.ReserveRequest request) {
        try {
            return delegate.reserveFunds(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ConfirmResponse> confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request) {
        try {
            return delegate.confirmTransaction(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.CompensateResponse> compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request) {
        try {
            return delegate.compensateTransaction(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }
}
