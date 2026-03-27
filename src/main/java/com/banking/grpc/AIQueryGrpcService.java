package com.banking.grpc;

import com.banking.proto.*;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;

import java.util.ArrayList;
import java.util.List;

/**
 * AI Query gRPC Service
 * ─────────────────────
 * Handles AIQueryService RPC calls.
 *
 * Flow:
 *   gRPC client → AIQueryGrpcService
 *               → Spring AI ChatClient (Claude)
 *               → Claude autonomously calls MCP tools (Python service)
 *               → Final answer returned over gRPC
 */
@GrpcService
public class AIQueryGrpcService extends AIQueryServiceGrpc.AIQueryServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(AIQueryGrpcService.class);
    private final ChatClient chatClient;

    public AIQueryGrpcService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * Unary RPC — returns full answer after all tool calls complete.
     */
    @Override
    public void query(
        AIQueryRequest request,
        StreamObserver<AIQueryResponse> responseObserver
    ) {
        try {
            log.debug("AI query from customer={}: {}", request.getCustomerId(), request.getMessage());

            List<Message> history = buildHistory(request.getChatHistoryList());

            String enrichedMessage = String.format(
                "[Customer ID: %s]\n\n%s",
                request.getCustomerId(),
                request.getMessage()
            );

            ChatResponse chatResponse = chatClient.prompt()
                .messages(history)
                .user(enrichedMessage)
                .call()
                .chatResponse();

            String answer = chatResponse.getResult().getOutput().getText();

            AIQueryResponse response = AIQueryResponse.newBuilder()
                .setAnswer(answer)
                .setSuccess(true)
                .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            log.error("AI query failed for customer={}", request.getCustomerId(), e);
            responseObserver.onNext(
                AIQueryResponse.newBuilder()
                    .setSuccess(false)
                    .setError("AI service temporarily unavailable: " + e.getMessage())
                    .build()
            );
            responseObserver.onCompleted();
        }
    }

    /**
     * Server-streaming RPC — streams answer chunks as Claude generates them.
     */
    @Override
    public void streamQuery(
        AIQueryRequest request,
        StreamObserver<AIQueryChunk> responseObserver
    ) {
        try {
            List<Message> history = buildHistory(request.getChatHistoryList());

            String enrichedMessage = String.format(
                "[Customer ID: %s]\n\n%s",
                request.getCustomerId(),
                request.getMessage()
            );

            chatClient.prompt()
                .messages(history)
                .user(enrichedMessage)
                .stream()
                .content()
                .doOnNext(chunk ->
                    responseObserver.onNext(
                        AIQueryChunk.newBuilder()
                            .setContent(chunk)
                            .setDone(false)
                            .build()
                    )
                )
                .doOnComplete(() -> {
                    responseObserver.onNext(
                        AIQueryChunk.newBuilder().setContent("").setDone(true).build()
                    );
                    responseObserver.onCompleted();
                })
                .doOnError(e -> {
                    log.error("Streaming error", e);
                    responseObserver.onError(e);
                })
                .subscribe();

        } catch (Exception e) {
            log.error("streamQuery failed", e);
            responseObserver.onError(e);
        }
    }

    private List<Message> buildHistory(List<ChatMessage> protoHistory) {
        List<Message> messages = new ArrayList<>();
        for (ChatMessage msg : protoHistory) {
            if ("human".equalsIgnoreCase(msg.getRole())) {
                messages.add(new UserMessage(msg.getContent()));
            } else {
                messages.add(new AssistantMessage(msg.getContent()));
            }
        }
        return messages;
    }
}
