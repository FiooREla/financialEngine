package com.bank.financialengine.ledger;

import io.quarkus.grpc.MutinyService;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ledger.proto")
public interface LedgerService extends MutinyService {

    io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ReserveResponse> reserveFunds(com.bank.financialengine.ledger.ReserveRequest request);

    io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ConfirmResponse> confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request);

    io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.CompensateResponse> compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request);
}
