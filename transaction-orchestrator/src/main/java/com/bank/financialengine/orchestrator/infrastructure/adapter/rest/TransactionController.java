package com.bank.financialengine.orchestrator.infrastructure.adapter.rest;

import com.bank.financialengine.orchestrator.application.service.TransactionSagaOrchestrator;
import com.bank.financialengine.orchestrator.domain.model.Transaction;
import com.bank.financialengine.orchestrator.infrastructure.adapter.grpc.TraceInterceptor;
import io.smallrye.common.annotation.RunOnVirtualThread;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionController {

    @Inject
    TransactionSagaOrchestrator orchestrator;

    public record TransactionRequest(String sourceAccountId, String destinationAccountId, long amountCents, String currencyCode) {}

    @POST
    @RunOnVirtualThread
    public Uni<Response> createTransaction(TransactionRequest request, @HeaderParam("X-Trace-Id") String traceId) {
        TraceInterceptor.setTraceId(traceId);
        
        try {
            Transaction transaction = new Transaction(
                    request.sourceAccountId(),
                    request.destinationAccountId(),
                    request.amountCents(),
                    request.currencyCode()
            );

            return orchestrator.processTransaction(transaction)
                    .map(tx -> {
                        return switch (tx.getState()) {
                            case COMPLETED -> Response.ok(tx).build();
                            case CANCELLED_COMPENSATED -> Response.status(422).entity(tx).build();
                            case FAILED -> Response.status(503).entity(tx).build();
                            default -> Response.status(202).entity(tx).build();
                        };
                    });
        } finally {
            TraceInterceptor.clear();
        }
    }

    @GET
    @Path("/{id}")
    @RunOnVirtualThread
    public Uni<Response> getTransaction(@PathParam("id") String id) {
        Transaction tx = orchestrator.getTransaction(id);
        if (tx == null) {
            return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
        }
        return Uni.createFrom().item(Response.ok(tx).build());
    }
}
