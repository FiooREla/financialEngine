package com.bank.financialengine.ledger;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.quarkus.Generated(value = "by gRPC proto compiler (version 1.65.1)", comments = "Source: ledger.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LedgerServiceGrpc {

    private LedgerServiceGrpc() {
    }

    public static final java.lang.String SERVICE_NAME = "com.bank.financialengine.ledger.LedgerService";

    // Static method descriptors that strictly reflect the proto.
    private static volatile io.grpc.MethodDescriptor<com.bank.financialengine.ledger.ReserveRequest, com.bank.financialengine.ledger.ReserveResponse> getReserveFundsMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ReserveFunds", requestType = com.bank.financialengine.ledger.ReserveRequest.class, responseType = com.bank.financialengine.ledger.ReserveResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.bank.financialengine.ledger.ReserveRequest, com.bank.financialengine.ledger.ReserveResponse> getReserveFundsMethod() {
        io.grpc.MethodDescriptor<com.bank.financialengine.ledger.ReserveRequest, com.bank.financialengine.ledger.ReserveResponse> getReserveFundsMethod;
        if ((getReserveFundsMethod = LedgerServiceGrpc.getReserveFundsMethod) == null) {
            synchronized (LedgerServiceGrpc.class) {
                if ((getReserveFundsMethod = LedgerServiceGrpc.getReserveFundsMethod) == null) {
                    LedgerServiceGrpc.getReserveFundsMethod = getReserveFundsMethod = io.grpc.MethodDescriptor.<com.bank.financialengine.ledger.ReserveRequest, com.bank.financialengine.ledger.ReserveResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReserveFunds")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.bank.financialengine.ledger.ReserveRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.bank.financialengine.ledger.ReserveResponse.getDefaultInstance())).setSchemaDescriptor(new LedgerServiceMethodDescriptorSupplier("ReserveFunds")).build();
                }
            }
        }
        return getReserveFundsMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.bank.financialengine.ledger.ConfirmRequest, com.bank.financialengine.ledger.ConfirmResponse> getConfirmTransactionMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ConfirmTransaction", requestType = com.bank.financialengine.ledger.ConfirmRequest.class, responseType = com.bank.financialengine.ledger.ConfirmResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.bank.financialengine.ledger.ConfirmRequest, com.bank.financialengine.ledger.ConfirmResponse> getConfirmTransactionMethod() {
        io.grpc.MethodDescriptor<com.bank.financialengine.ledger.ConfirmRequest, com.bank.financialengine.ledger.ConfirmResponse> getConfirmTransactionMethod;
        if ((getConfirmTransactionMethod = LedgerServiceGrpc.getConfirmTransactionMethod) == null) {
            synchronized (LedgerServiceGrpc.class) {
                if ((getConfirmTransactionMethod = LedgerServiceGrpc.getConfirmTransactionMethod) == null) {
                    LedgerServiceGrpc.getConfirmTransactionMethod = getConfirmTransactionMethod = io.grpc.MethodDescriptor.<com.bank.financialengine.ledger.ConfirmRequest, com.bank.financialengine.ledger.ConfirmResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ConfirmTransaction")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.bank.financialengine.ledger.ConfirmRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.bank.financialengine.ledger.ConfirmResponse.getDefaultInstance())).setSchemaDescriptor(new LedgerServiceMethodDescriptorSupplier("ConfirmTransaction")).build();
                }
            }
        }
        return getConfirmTransactionMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.bank.financialengine.ledger.CompensateRequest, com.bank.financialengine.ledger.CompensateResponse> getCompensateTransactionMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "CompensateTransaction", requestType = com.bank.financialengine.ledger.CompensateRequest.class, responseType = com.bank.financialengine.ledger.CompensateResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.bank.financialengine.ledger.CompensateRequest, com.bank.financialengine.ledger.CompensateResponse> getCompensateTransactionMethod() {
        io.grpc.MethodDescriptor<com.bank.financialengine.ledger.CompensateRequest, com.bank.financialengine.ledger.CompensateResponse> getCompensateTransactionMethod;
        if ((getCompensateTransactionMethod = LedgerServiceGrpc.getCompensateTransactionMethod) == null) {
            synchronized (LedgerServiceGrpc.class) {
                if ((getCompensateTransactionMethod = LedgerServiceGrpc.getCompensateTransactionMethod) == null) {
                    LedgerServiceGrpc.getCompensateTransactionMethod = getCompensateTransactionMethod = io.grpc.MethodDescriptor.<com.bank.financialengine.ledger.CompensateRequest, com.bank.financialengine.ledger.CompensateResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "CompensateTransaction")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.bank.financialengine.ledger.CompensateRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.bank.financialengine.ledger.CompensateResponse.getDefaultInstance())).setSchemaDescriptor(new LedgerServiceMethodDescriptorSupplier("CompensateTransaction")).build();
                }
            }
        }
        return getCompensateTransactionMethod;
    }

    /**
     * Creates a new async stub that supports all call types for the service
     */
    public static LedgerServiceStub newStub(io.grpc.Channel channel) {
        io.grpc.stub.AbstractStub.StubFactory<LedgerServiceStub> factory = new io.grpc.stub.AbstractStub.StubFactory<LedgerServiceStub>() {

            @java.lang.Override
            public LedgerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                return new LedgerServiceStub(channel, callOptions);
            }
        };
        return LedgerServiceStub.newStub(factory, channel);
    }

    /**
     * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     */
    public static LedgerServiceBlockingStub newBlockingStub(io.grpc.Channel channel) {
        io.grpc.stub.AbstractStub.StubFactory<LedgerServiceBlockingStub> factory = new io.grpc.stub.AbstractStub.StubFactory<LedgerServiceBlockingStub>() {

            @java.lang.Override
            public LedgerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                return new LedgerServiceBlockingStub(channel, callOptions);
            }
        };
        return LedgerServiceBlockingStub.newStub(factory, channel);
    }

    /**
     * Creates a new ListenableFuture-style stub that supports unary calls on the service
     */
    public static LedgerServiceFutureStub newFutureStub(io.grpc.Channel channel) {
        io.grpc.stub.AbstractStub.StubFactory<LedgerServiceFutureStub> factory = new io.grpc.stub.AbstractStub.StubFactory<LedgerServiceFutureStub>() {

            @java.lang.Override
            public LedgerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                return new LedgerServiceFutureStub(channel, callOptions);
            }
        };
        return LedgerServiceFutureStub.newStub(factory, channel);
    }

    /**
     */
    public interface AsyncService {

        /**
         */
        default void reserveFunds(com.bank.financialengine.ledger.ReserveRequest request, io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ReserveResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReserveFundsMethod(), responseObserver);
        }

        /**
         */
        default void confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request, io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ConfirmResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConfirmTransactionMethod(), responseObserver);
        }

        /**
         */
        default void compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request, io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.CompensateResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompensateTransactionMethod(), responseObserver);
        }
    }

    /**
     * Base class for the server implementation of the service LedgerService.
     */
    public static abstract class LedgerServiceImplBase implements io.grpc.BindableService, AsyncService {

        @java.lang.Override
        public io.grpc.ServerServiceDefinition bindService() {
            return LedgerServiceGrpc.bindService(this);
        }
    }

    /**
     * A stub to allow clients to do asynchronous rpc calls to service LedgerService.
     */
    public static class LedgerServiceStub extends io.grpc.stub.AbstractAsyncStub<LedgerServiceStub> {

        private LedgerServiceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected LedgerServiceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new LedgerServiceStub(channel, callOptions);
        }

        /**
         */
        public void reserveFunds(com.bank.financialengine.ledger.ReserveRequest request, io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ReserveResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getReserveFundsMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request, io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ConfirmResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getConfirmTransactionMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request, io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.CompensateResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getCompensateTransactionMethod(), getCallOptions()), request, responseObserver);
        }
    }

    /**
     * A stub to allow clients to do synchronous rpc calls to service LedgerService.
     */
    public static class LedgerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<LedgerServiceBlockingStub> {

        private LedgerServiceBlockingStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected LedgerServiceBlockingStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new LedgerServiceBlockingStub(channel, callOptions);
        }

        /**
         */
        public com.bank.financialengine.ledger.ReserveResponse reserveFunds(com.bank.financialengine.ledger.ReserveRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getReserveFundsMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.bank.financialengine.ledger.ConfirmResponse confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getConfirmTransactionMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.bank.financialengine.ledger.CompensateResponse compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getCompensateTransactionMethod(), getCallOptions(), request);
        }
    }

    /**
     * A stub to allow clients to do ListenableFuture-style rpc calls to service LedgerService.
     */
    public static class LedgerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<LedgerServiceFutureStub> {

        private LedgerServiceFutureStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected LedgerServiceFutureStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new LedgerServiceFutureStub(channel, callOptions);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.bank.financialengine.ledger.ReserveResponse> reserveFunds(com.bank.financialengine.ledger.ReserveRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getReserveFundsMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.bank.financialengine.ledger.ConfirmResponse> confirmTransaction(com.bank.financialengine.ledger.ConfirmRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getConfirmTransactionMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.bank.financialengine.ledger.CompensateResponse> compensateTransaction(com.bank.financialengine.ledger.CompensateRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getCompensateTransactionMethod(), getCallOptions()), request);
        }
    }

    private static final int METHODID_RESERVE_FUNDS = 0;

    private static final int METHODID_CONFIRM_TRANSACTION = 1;

    private static final int METHODID_COMPENSATE_TRANSACTION = 2;

    private static final class MethodHandlers<Req, Resp> implements io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>, io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

        private final AsyncService serviceImpl;

        private final int methodId;

        MethodHandlers(AsyncService serviceImpl, int methodId) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                case METHODID_RESERVE_FUNDS:
                    serviceImpl.reserveFunds((com.bank.financialengine.ledger.ReserveRequest) request, (io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ReserveResponse>) responseObserver);
                    break;
                case METHODID_CONFIRM_TRANSACTION:
                    serviceImpl.confirmTransaction((com.bank.financialengine.ledger.ConfirmRequest) request, (io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.ConfirmResponse>) responseObserver);
                    break;
                case METHODID_COMPENSATE_TRANSACTION:
                    serviceImpl.compensateTransaction((com.bank.financialengine.ledger.CompensateRequest) request, (io.grpc.stub.StreamObserver<com.bank.financialengine.ledger.CompensateResponse>) responseObserver);
                    break;
                default:
                    throw new AssertionError();
            }
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                default:
                    throw new AssertionError();
            }
        }
    }

    public static io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor()).addMethod(getReserveFundsMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.bank.financialengine.ledger.ReserveRequest, com.bank.financialengine.ledger.ReserveResponse>(service, METHODID_RESERVE_FUNDS))).addMethod(getConfirmTransactionMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.bank.financialengine.ledger.ConfirmRequest, com.bank.financialengine.ledger.ConfirmResponse>(service, METHODID_CONFIRM_TRANSACTION))).addMethod(getCompensateTransactionMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.bank.financialengine.ledger.CompensateRequest, com.bank.financialengine.ledger.CompensateResponse>(service, METHODID_COMPENSATE_TRANSACTION))).build();
    }

    private static abstract class LedgerServiceBaseDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {

        LedgerServiceBaseDescriptorSupplier() {
        }

        @java.lang.Override
        public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
            return com.bank.financialengine.ledger.LedgerProto.getDescriptor();
        }

        @java.lang.Override
        public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
            return getFileDescriptor().findServiceByName("LedgerService");
        }
    }

    private static final class LedgerServiceFileDescriptorSupplier extends LedgerServiceBaseDescriptorSupplier {

        LedgerServiceFileDescriptorSupplier() {
        }
    }

    private static final class LedgerServiceMethodDescriptorSupplier extends LedgerServiceBaseDescriptorSupplier implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {

        private final java.lang.String methodName;

        LedgerServiceMethodDescriptorSupplier(java.lang.String methodName) {
            this.methodName = methodName;
        }

        @java.lang.Override
        public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
            return getServiceDescriptor().findMethodByName(methodName);
        }
    }

    private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

    public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        io.grpc.ServiceDescriptor result = serviceDescriptor;
        if (result == null) {
            synchronized (LedgerServiceGrpc.class) {
                result = serviceDescriptor;
                if (result == null) {
                    serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME).setSchemaDescriptor(new LedgerServiceFileDescriptorSupplier()).addMethod(getReserveFundsMethod()).addMethod(getConfirmTransactionMethod()).addMethod(getCompensateTransactionMethod()).build();
                }
            }
        }
        return result;
    }
}
