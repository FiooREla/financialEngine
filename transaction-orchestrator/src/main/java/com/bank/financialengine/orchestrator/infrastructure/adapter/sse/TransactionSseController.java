package com.bank.financialengine.orchestrator.infrastructure.adapter.sse;

import com.bank.financialengine.orchestrator.application.service.EventBroadcaster;
import com.bank.financialengine.orchestrator.domain.model.TransactionEvent;
import io.smallrye.mutiny.Multi;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1/transactions/stream")
public class TransactionSseController {

    @Inject
    EventBroadcaster eventBroadcaster;

    @GET
    @Produces(MediaType.SERVER_SENT_EVENTS)
    public Multi<TransactionEvent> stream() {
        return eventBroadcaster.getStream();
    }
}
