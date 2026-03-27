package com.banking.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.63.0)",
    comments = "Source: banking.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AIQueryServiceGrpc {

  private AIQueryServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "banking.AIQueryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.banking.proto.AIQueryRequest,
      com.banking.proto.AIQueryResponse> getQueryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Query",
      requestType = com.banking.proto.AIQueryRequest.class,
      responseType = com.banking.proto.AIQueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.banking.proto.AIQueryRequest,
      com.banking.proto.AIQueryResponse> getQueryMethod() {
    io.grpc.MethodDescriptor<com.banking.proto.AIQueryRequest, com.banking.proto.AIQueryResponse> getQueryMethod;
    if ((getQueryMethod = AIQueryServiceGrpc.getQueryMethod) == null) {
      synchronized (AIQueryServiceGrpc.class) {
        if ((getQueryMethod = AIQueryServiceGrpc.getQueryMethod) == null) {
          AIQueryServiceGrpc.getQueryMethod = getQueryMethod =
              io.grpc.MethodDescriptor.<com.banking.proto.AIQueryRequest, com.banking.proto.AIQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Query"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.AIQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.AIQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AIQueryServiceMethodDescriptorSupplier("Query"))
              .build();
        }
      }
    }
    return getQueryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.banking.proto.AIQueryRequest,
      com.banking.proto.AIQueryChunk> getStreamQueryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamQuery",
      requestType = com.banking.proto.AIQueryRequest.class,
      responseType = com.banking.proto.AIQueryChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.banking.proto.AIQueryRequest,
      com.banking.proto.AIQueryChunk> getStreamQueryMethod() {
    io.grpc.MethodDescriptor<com.banking.proto.AIQueryRequest, com.banking.proto.AIQueryChunk> getStreamQueryMethod;
    if ((getStreamQueryMethod = AIQueryServiceGrpc.getStreamQueryMethod) == null) {
      synchronized (AIQueryServiceGrpc.class) {
        if ((getStreamQueryMethod = AIQueryServiceGrpc.getStreamQueryMethod) == null) {
          AIQueryServiceGrpc.getStreamQueryMethod = getStreamQueryMethod =
              io.grpc.MethodDescriptor.<com.banking.proto.AIQueryRequest, com.banking.proto.AIQueryChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamQuery"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.AIQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.banking.proto.AIQueryChunk.getDefaultInstance()))
              .setSchemaDescriptor(new AIQueryServiceMethodDescriptorSupplier("StreamQuery"))
              .build();
        }
      }
    }
    return getStreamQueryMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AIQueryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIQueryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIQueryServiceStub>() {
        @java.lang.Override
        public AIQueryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIQueryServiceStub(channel, callOptions);
        }
      };
    return AIQueryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AIQueryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIQueryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIQueryServiceBlockingStub>() {
        @java.lang.Override
        public AIQueryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIQueryServiceBlockingStub(channel, callOptions);
        }
      };
    return AIQueryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AIQueryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIQueryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIQueryServiceFutureStub>() {
        @java.lang.Override
        public AIQueryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIQueryServiceFutureStub(channel, callOptions);
        }
      };
    return AIQueryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void query(com.banking.proto.AIQueryRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.AIQueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryMethod(), responseObserver);
    }

    /**
     */
    default void streamQuery(com.banking.proto.AIQueryRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.AIQueryChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamQueryMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AIQueryService.
   */
  public static abstract class AIQueryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AIQueryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AIQueryService.
   */
  public static final class AIQueryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AIQueryServiceStub> {
    private AIQueryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIQueryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIQueryServiceStub(channel, callOptions);
    }

    /**
     */
    public void query(com.banking.proto.AIQueryRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.AIQueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamQuery(com.banking.proto.AIQueryRequest request,
        io.grpc.stub.StreamObserver<com.banking.proto.AIQueryChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamQueryMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AIQueryService.
   */
  public static final class AIQueryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AIQueryServiceBlockingStub> {
    private AIQueryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIQueryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIQueryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.banking.proto.AIQueryResponse query(com.banking.proto.AIQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.banking.proto.AIQueryChunk> streamQuery(
        com.banking.proto.AIQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamQueryMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AIQueryService.
   */
  public static final class AIQueryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AIQueryServiceFutureStub> {
    private AIQueryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIQueryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIQueryServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.banking.proto.AIQueryResponse> query(
        com.banking.proto.AIQueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY = 0;
  private static final int METHODID_STREAM_QUERY = 1;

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
        case METHODID_QUERY:
          serviceImpl.query((com.banking.proto.AIQueryRequest) request,
              (io.grpc.stub.StreamObserver<com.banking.proto.AIQueryResponse>) responseObserver);
          break;
        case METHODID_STREAM_QUERY:
          serviceImpl.streamQuery((com.banking.proto.AIQueryRequest) request,
              (io.grpc.stub.StreamObserver<com.banking.proto.AIQueryChunk>) responseObserver);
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
          getQueryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.banking.proto.AIQueryRequest,
              com.banking.proto.AIQueryResponse>(
                service, METHODID_QUERY)))
        .addMethod(
          getStreamQueryMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.banking.proto.AIQueryRequest,
              com.banking.proto.AIQueryChunk>(
                service, METHODID_STREAM_QUERY)))
        .build();
  }

  private static abstract class AIQueryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AIQueryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.banking.proto.BankingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AIQueryService");
    }
  }

  private static final class AIQueryServiceFileDescriptorSupplier
      extends AIQueryServiceBaseDescriptorSupplier {
    AIQueryServiceFileDescriptorSupplier() {}
  }

  private static final class AIQueryServiceMethodDescriptorSupplier
      extends AIQueryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AIQueryServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (AIQueryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AIQueryServiceFileDescriptorSupplier())
              .addMethod(getQueryMethod())
              .addMethod(getStreamQueryMethod())
              .build();
        }
      }
    }
    return result;
  }
}
