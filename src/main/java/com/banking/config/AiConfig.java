package com.banking.config;

import java.util.Optional;
import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * AI Configuration
 * ─────────────────
 * Builds a Spring AI ChatClient backed by Claude (Anthropic).
 * MCP tools are auto-discovered from the Python server at startup via
 * SyncMcpToolCallbackProvider (configured by spring-ai-mcp-client-spring-boot-starter).
 *
 * Flow:
 *   User query → ChatClient → Claude API
 *                              ↓ (Claude decides which tool to call)
 *                           SyncMcpToolCallback
 *                              ↓ (fires over SSE)
 *                           Python MCP Server → DB → result
 *                              ↓
 *                           Claude writes final answer
 */
@Configuration
public class AiConfig {

    private static final String SYSTEM_PROMPT = """
            You are a knowledgeable and helpful banking assistant for a modern Indian digital bank.

            You have access to real-time banking tools that query the customer's financial data.

            Rules:
            - ALWAYS call the relevant tool(s) before answering any financial question. Never guess numbers.
            - For broad questions like "give me an overview", call multiple tools.
            - Format all currency as ₹ with Indian number formatting (e.g. ₹1,25,430.75).
            - Be concise, clear, and professional.
            - Proactively surface insights: upcoming EMIs, high spending categories, low balance warnings.
            - The customer_id is injected into every message — use it directly in tool calls.
            """;

    @Bean
    public ChatClient chatClient(
            AnthropicChatModel chatModel,
            Optional<SyncMcpToolCallbackProvider> toolCallbackProvider
    ) {
        ChatClient.Builder builder = ChatClient.builder(chatModel)
                .defaultSystem(SYSTEM_PROMPT);
        toolCallbackProvider.ifPresent(p -> builder.defaultTools(p.getToolCallbacks()));
        return builder.build();
    }
}
