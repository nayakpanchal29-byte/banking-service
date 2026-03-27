package com.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Banking Service — Main Entry Point
 * ────────────────────────────────────
 * Ports:
 *   8080  →  WebMVC REST  (JSON + XML)
 *   9090  →  gRPC         (Protobuf)
 *
 * On startup:
 *   - Spring Boot connects to Python MCP server via SSE (McpClientConfig)
 *   - Claude tools are registered as FunctionCallbacks (AiConfig)
 *   - PostgreSQL schema is validated via JPA
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.banking.repository")
public class BankingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankingServiceApplication.class, args);
    }
}
