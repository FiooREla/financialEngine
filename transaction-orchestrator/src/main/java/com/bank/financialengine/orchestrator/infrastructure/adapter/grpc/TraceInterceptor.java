package com.bank.financialengine.orchestrator.infrastructure.adapter.grpc;

import io.grpc.*;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

import io.quarkus.grpc.GlobalInterceptor;

@ApplicationScoped
@GlobalInterceptor
public class TraceInterceptor implements ClientInterceptor {

    public static final Metadata.Key<String> TRACE_ID_KEY =
            Metadata.Key.of("X-Trace-Id", Metadata.ASCII_STRING_MARSHALLER);

    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    public static void setTraceId(String traceId) {
        TRACE_ID.set(traceId != null ? traceId : UUID.randomUUID().toString());
    }

    public static void clear() {
        TRACE_ID.remove();
    }

    @Override
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
            MethodDescriptor<ReqT, RespT> method,
            CallOptions callOptions,
            Channel next) {

        return new ForwardingClientCall.SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
            @Override
            public void start(Listener<RespT> responseListener, Metadata headers) {
                String traceId = TRACE_ID.get();
                if (traceId != null) {
                    headers.put(TRACE_ID_KEY, traceId);
                }
                super.start(responseListener, headers);
            }
        };
    }
}
