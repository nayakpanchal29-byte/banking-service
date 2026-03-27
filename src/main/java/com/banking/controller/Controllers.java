package com.banking.controller;

import com.banking.dto.*;
import com.banking.entity.*;
import com.banking.repository.*;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * WebMVC REST Controllers
 * ────────────────────────
 * Runs on port 8080 alongside the gRPC server (port 9090).
 *
 * All endpoints accept BOTH:
 *   Content-Type: application/json   →  JSON body
 *   Content-Type: application/xml    →  XML body  (Jackson XML)
 *   Accept:       application/xml    →  XML response
 */


// ═══════════════════════════════════════════════════════════════
//  Account Controller
// ═══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/v1/accounts")
class AccountController {

    private static final Logger log = LoggerFactory.getLogger(AccountController.class);
    private final AccountRepository accountRepository;

    AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    /** GET /api/v1/accounts/customer/{customerId} */
    @GetMapping(
        value    = "/customer/{customerId}",
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ResponseEntity<AccountSummaryDto> getAccountsByCustomer(
            @PathVariable String customerId
    ) {
        List<Account> accounts = accountRepository
                .findByCustomerId(UUID.fromString(customerId));

        double totalBalance = accounts.stream()
                .filter(a -> a.isActive())
                .mapToDouble(a -> a.getBalance().doubleValue())
                .sum();

        return ResponseEntity.ok(new AccountSummaryDto(
                accounts.stream().map(AccountDto::from).toList(),
                totalBalance,
                "INR"
        ));
    }

    /** GET /api/v1/accounts/{accountId} */
    @GetMapping(
        value    = "/{accountId}",
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ResponseEntity<AccountDto> getAccount(@PathVariable String accountId) {
        return accountRepository.findById(UUID.fromString(accountId))
                .map(AccountDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}


// ═══════════════════════════════════════════════════════════════
//  Transaction Controller
// ═══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/v1/transactions")
class TransactionController {

    private static final Logger log = LoggerFactory.getLogger(TransactionController.class);
    private final TransactionRepository transactionRepository;

    TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    /** GET /api/v1/transactions/account/{accountId}?days=30&limit=20 */
    @GetMapping(
        value    = "/account/{accountId}",
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ResponseEntity<TransactionListDto> getTransactions(
            @PathVariable                        String accountId,
            @RequestParam(defaultValue = "30")   int    days,
            @RequestParam(defaultValue = "20")   int    limit
    ) {
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        var page = transactionRepository.findByAccountIdSince(
                UUID.fromString(accountId),
                since,
                PageRequest.of(0, limit)
        );
        return ResponseEntity.ok(new TransactionListDto(
                page.stream().map(TransactionDto::from).toList(),
                (int) page.getTotalElements()
        ));
    }

    /** GET /api/v1/transactions/account/{accountId}/search?keyword=Swiggy */
    @GetMapping(
        value    = "/account/{accountId}/search",
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ResponseEntity<TransactionListDto> searchTransactions(
            @PathVariable                      String accountId,
            @RequestParam                      String keyword,
            @RequestParam(defaultValue = "90") int    days
    ) {
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        List<Transaction> results = transactionRepository.searchByKeyword(
                UUID.fromString(accountId), keyword, since
        );
        return ResponseEntity.ok(new TransactionListDto(
                results.stream().map(TransactionDto::from).toList(),
                results.size()
        ));
    }
}


// ═══════════════════════════════════════════════════════════════
//  Loan Controller
// ═══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/v1/loans")
class LoanController {

    private static final Logger log = LoggerFactory.getLogger(LoanController.class);
    private final LoanRepository loanRepository;

    LoanController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    /** GET /api/v1/loans/customer/{customerId} */
    @GetMapping(
        value    = "/customer/{customerId}",
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ResponseEntity<LoanSummaryDto> getLoansByCustomer(
            @PathVariable String customerId
    ) {
        List<Loan> loans = loanRepository
                .findByCustomerId(UUID.fromString(customerId));

        double totalOutstanding = loans.stream()
                .mapToDouble(l -> l.getOutstandingAmount().doubleValue())
                .sum();

        return ResponseEntity.ok(new LoanSummaryDto(
                loans.stream().map(LoanDto::from).toList(),
                totalOutstanding
        ));
    }
}


// ═══════════════════════════════════════════════════════════════
//  AI Query Controller
// ═══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/v1/ai")
class AIQueryController {

    private static final Logger log = LoggerFactory.getLogger(AIQueryController.class);
    private final ChatClient chatClient;

    AIQueryController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * POST /api/v1/ai/query
     *
     * Accepts JSON or XML body.
     * Claude calls MCP tools (Python) autonomously and returns the answer.
     *
     * Example JSON body:
     * {
     *   "customerId": "11111111-1111-1111-1111-111111111111",
     *   "message":    "What is my balance and next EMI?"
     * }
     */
    @PostMapping(
        value    = "/query",
        consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ResponseEntity<AIQueryResponseDto> query(
            @Valid @RequestBody AIQueryRequestDto request
    ) {
        log.debug("REST AI query — customer={}", request.getCustomerId());

        try {
            String enrichedMessage = String.format(
                    "[Customer ID: %s]\n\n%s",
                    request.getCustomerId(),
                    request.getMessage()
            );

            String answer = chatClient.prompt()
                    .user(enrichedMessage)
                    .call()
                    .content();

            return ResponseEntity.ok(new AIQueryResponseDto(answer, true, null));

        } catch (Exception e) {
            log.error("AI REST query failed", e);
            return ResponseEntity.internalServerError()
                    .body(new AIQueryResponseDto(null, false, e.getMessage()));
        }
    }
}
