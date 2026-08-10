package com.bank.financialengine.ledger;

import java.util.function.BiFunction;
import io.quarkus.grpc.MutinyClient;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ledger.proto")
public class LedgerServiceClient implements LedgerService, MutinyClient<MutinyLedgerServiceGrpc.MutinyLedgerServiceStub> {

    private final MutinyLedgerServiceGrpc.MutinyLedgerServiceStub stub;

    public LedgerServiceClient(String name, io.grpc.Channel channel, BiFunction<String, MutinyLedgerServiceGrpc.MutinyLedgerServiceStub, MutinyLedgerServiceGrpc.MutinyLedgerServiceStub> stubConfigurator) {
        this.stub = stubConfigurator.apply(name, MutinyLedgerServiceGrpc.newMutinyStub(channel));
    }

    private LedgerServiceClient(MutinyLedgerServiceGrpc.MutinyLedgerServiceStub stub) {
        this.stub = stub;
    }

    public LedgerServiceClient newInstanceWithStub(MutinyLedgerServiceGrpc.MutinyLedgerServiceStub stub) {
        return new LedgerServiceClient(stub);
    }

    @Override
    public MutinyLedgerServiceGrpc.MutinyLedgerServiceStub getStub() {
        return stub;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ReserveResponse> reserveFunds(com.bank.financialengine.ledger.ReserveRequest request) {
        return stub.reserveFunds(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ConfirmResponse> confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request) {
        return stub.confirmTransaction(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.CompensateResponse> compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request) {
        return stub.compensateTransaction(request);
    }
}
