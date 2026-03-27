package com.banking.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.63.0)",
    comments = "Source: banking.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LoanServiceGrpc {

  private LoanServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "banking.LoanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.banking.proto.LoanDetailsRequest,
      com.banking.proto.LoanDetailsResponse> getGetLoanDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLoanDetails",
      requestType = com.banking.proto.LoanDetailsRequest.class,
      responseType = com.banking.proto.LoanDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.banking.proto.LoanDetailsRequest,
      com.banking.proto.LoanDetailsResponse> getGetLoanDetailsMethod() {
    io.grpc.MethodDescriptor<com.banking.proto.LoanDetailsRequest, com.banking.proto.LoanDetailsResponse> getGetLoanDetailsMethod;
    if ((getGetLoanDetailsMethod = LoanServiceGrpc.getGetLoanDetailsMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getGetLoanDetailsMethod = LoanServiceGrpc.getGetLoanDetailsMethod) == null) {
          LoanServiceGrpc.getGetLoanDetailsMethod = getGetLoanDetailsMethod =
              io.grpc.MethodDescriptor.<com.banking.proto.LoanDetailsRequest, com.banking.proto.LoanDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLoanDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.LoanDetailsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.LoanDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("GetLoanDetails"))
              .build();
        }
      }
    }
    return getGetLoanDetailsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.banking.proto.LoanByIdRequest,
      com.banking.proto.LoanResponse> getGetLoanByIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLoanById",
      requestType = com.banking.proto.LoanByIdRequest.class,
      responseType = com.banking.proto.LoanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.banking.proto.LoanByIdRequest,
      com.banking.proto.LoanResponse> getGetLoanByIdMethod() {
    io.grpc.MethodDescriptor<com.banking.proto.LoanByIdRequest, com.banking.proto.LoanResponse> getGetLoanByIdMethod;
    if ((getGetLoanByIdMethod = LoanServiceGrpc.getGetLoanByIdMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getGetLoanByIdMethod = LoanServiceGrpc.getGetLoanByIdMethod) == null) {
          LoanServiceGrpc.getGetLoanByIdMethod = getGetLoanByIdMethod =
              io.grpc.MethodDescriptor.<com.banking.proto.LoanByIdRequest, com.banking.proto.LoanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLoanById"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.LoanByIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.LoanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("GetLoanById"))
              .build();
        }
      }
    }
    return getGetLoanByIdMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LoanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoanServiceStub>() {
        @java.lang.Override
        public LoanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoanServiceStub(channel, callOptions);
        }
      };
    return LoanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LoanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoanServiceBlockingStub>() {
        @java.lang.Override
        public LoanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoanServiceBlockingStub(channel, callOptions);
        }
      };
    return LoanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LoanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoanServiceFutureStub>() {
        @java.lang.Override
        public LoanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoanServiceFutureStub(channel, callOptions);
        }
      };
    return LoanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void getLoanDetails(com.banking.proto.LoanDetailsRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.LoanDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLoanDetailsMethod(), responseObserver);
    }

    /**
     */
    default void getLoanById(com.banking.proto.LoanByIdRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.LoanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLoanByIdMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LoanService.
   */
  public static abstract class LoanServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LoanServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LoanService.
   */
  public static final class LoanServiceStub
      extends io.grpc.stub.AbstractAsyncStub<LoanServiceStub> {
    private LoanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoanServiceStub(channel, callOptions);
    }

    /**
     */
    public void getLoanDetails(com.banking.proto.LoanDetailsRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.LoanDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLoanDetailsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getLoanById(com.banking.proto.LoanByIdRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.LoanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLoanByIdMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LoanService.
   */
  public static final class LoanServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LoanServiceBlockingStub> {
    private LoanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoanServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.banking.proto.LoanDetailsResponse getLoanDetails(com.banking.proto.LoanDetailsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLoanDetailsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.banking.proto.LoanResponse getLoanById(com.banking.proto.LoanByIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLoanByIdMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoanService.
   */
  public static final class LoanServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<LoanServiceFutureStub> {
    private LoanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoanServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.banking.proto.LoanDetailsResponse> getLoanDetails(
        com.banking.proto.LoanDetailsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLoanDetailsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.banking.proto.LoanResponse> getLoanById(
        com.banking.proto.LoanByIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLoanByIdMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_LOAN_DETAILS = 0;
  private static final int METHODID_GET_LOAN_BY_ID = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_LOAN_DETAILS:
          serviceImpl.getLoanDetails((com.banking.proto.LoanDetailsRequest) request,
              (io.grpc.stub.StreamObserver<com.banking.proto.LoanDetailsResponse>) responseObserver);
          break;
        case METHODID_GET_LOAN_BY_ID:
          serviceImpl.getLoanById((com.banking.proto.LoanByIdRequest) request,
              (io.grpc.stub.StreamObserver<com.banking.proto.LoanResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetLoanDetailsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.banking.proto.LoanDetailsRequest,
              com.banking.proto.LoanDetailsResponse>(
                service, METHODID_GET_LOAN_DETAILS)))
        .addMethod(
          getGetLoanByIdMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.banking.proto.LoanByIdRequest,
              com.banking.proto.LoanResponse>(
                service, METHODID_GET_LOAN_BY_ID)))
        .build();
  }

  private static abstract class LoanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LoanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.banking.proto.BankingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LoanService");
    }
  }

  private static final class LoanServiceFileDescriptorSupplier
      extends LoanServiceBaseDescriptorSupplier {
    LoanServiceFileDescriptorSupplier() {}
  }

  private static final class LoanServiceMethodDescriptorSupplier
      extends LoanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    LoanServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (LoanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LoanServiceFileDescriptorSupplier())
              .addMethod(getGetLoanDetailsMethod())
              .addMethod(getGetLoanByIdMethod())
              .build();
        }
      }
    }
    return result;
  }
}
