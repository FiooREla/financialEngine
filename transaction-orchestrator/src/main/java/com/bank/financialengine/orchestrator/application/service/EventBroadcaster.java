package com.bank.financialengine.orchestrator.application.service;

import com.bank.financialengine.orchestrator.domain.model.TransactionEvent;
import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.operators.multi.processors.BroadcastProcessor;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EventBroadcaster {

    private final BroadcastProcessor<TransactionEvent> processor = BroadcastProcessor.create();

    public void broadcast(TransactionEvent event) {
        processor.onNext(event);
    }

    public Multi<TransactionEvent> getStream() {
        return processor;
    }
}
