package com.bank.financialengine.ledger;

import static com.bank.financialengine.ledger.LedgerServiceGrpc.getServiceDescriptor;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ledger.proto")
public final class MutinyLedgerServiceGrpc implements io.quarkus.grpc.MutinyGrpc {

    private MutinyLedgerServiceGrpc() {
    }

    public static MutinyLedgerServiceStub newMutinyStub(io.grpc.Channel channel) {
        return new MutinyLedgerServiceStub(channel);
    }

    public static class MutinyLedgerServiceStub extends io.grpc.stub.AbstractStub<MutinyLedgerServiceStub> implements io.quarkus.grpc.MutinyStub {

        private LedgerServiceGrpc.LedgerServiceStub delegateStub;

        private MutinyLedgerServiceStub(io.grpc.Channel channel) {
            super(channel);
            delegateStub = LedgerServiceGrpc.newStub(channel);
        }

        private MutinyLedgerServiceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
            delegateStub = LedgerServiceGrpc.newStub(channel).build(channel, callOptions);
        }

        @Override
        protected MutinyLedgerServiceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new MutinyLedgerServiceStub(channel, callOptions);
        }

        public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ReserveResponse> reserveFunds(com.bank.financialengine.ledger.ReserveRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::reserveFunds);
        }

        public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ConfirmResponse> confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::confirmTransaction);
        }

        public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.CompensateResponse> compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::compensateTransaction);
        }
    }

    public static abstract class LedgerServiceImplBase implements io.grpc.BindableService {

        private String compression;

        /**
         * Set whether the server will try to use a compressed response.
         *
         * @param compression the compression, e.g {@code gzip}
         */
        public LedgerServiceImplBase withCompression(String compression) {
            this.compression = compression;
            return this;
        }

        public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ReserveResponse> reserveFunds(com.bank.financialengine.ledger.ReserveRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.ConfirmResponse> confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.bank.financialengine.ledger.CompensateResponse> compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        @java.lang.Override
        public io.grpc.ServerServiceDefinition bindService() {
            return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor()).addMethod(com.bank.financialengine.ledger.LedgerServiceGrpc.getReserveFundsMethod(), asyncUnaryCall(new MethodHandlers<com.bank.financialengine.ledger.ReserveRequest, com.bank.financialengine.ledger.ReserveResponse>(this, METHODID_RESERVE_FUNDS, compression))).addMethod(com.bank.financialengine.ledger.LedgerServiceGrpc.getConfirmTransactionMethod(), asyncUnaryCall(new MethodHandlers<com.bank.financialengine.ledger.ConfirmRequest, com.bank.financialengine.ledger.ConfirmResponse>(this, METHODID_CONFIRM_TRANSACTION, compression))).addMethod(com.bank.financialengine.ledger.LedgerServiceGrpc.getCompensateTransactionMethod(), asyncUnaryCall(new MethodHandlers<com.bank.financialengine.ledger.CompensateRequest, com.bank.financialengine.ledger.CompensateResponse>(this, METHODID_COMPENSATE_TRANSACTION, compression))).build();
        }
    }

    private static final int METHODID_RESERVE_FUNDS = 0;

    private static final int METHODID_CONFIRM_TRANSACTION = 1;

    private static final int METHODID_COMPENSATE_TRANSACTION = 2;

    private static final class MethodHandlers<Req, Resp> implements io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>, io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

        private final LedgerServiceImplBase serviceImpl;

        private final int methodId;

        private final String compression;

        MethodHandlers(LedgerServiceImplBase serviceImpl, int methodId, String compression) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
            this.compression = compression;
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                case METHODID_RESERVE_FUNDS:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.bank.financialengine.ledger.ReserveRequest) request, (io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ReserveResponse>) responseObserver, compression, serviceImpl::reserveFunds);
                    break;
                case METHODID_CONFIRM_TRANSACTION:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.bank.financialengine.ledger.ConfirmRequest) request, (io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ConfirmResponse>) responseObserver, compression, serviceImpl::confirmTransaction);
                    break;
                case METHODID_COMPENSATE_TRANSACTION:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.bank.financialengine.ledger.CompensateRequest) request, (io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.CompensateResponse>) responseObserver, compression, serviceImpl::compensateTransaction);
                    break;
                default:
                    throw new java.lang.AssertionError();
            }
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                default:
                    throw new java.lang.AssertionError();
            }
        }
    }
}
