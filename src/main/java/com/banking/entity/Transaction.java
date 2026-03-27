package com.banking.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Transaction {

    public enum TransactionType  { CREDIT, DEBIT, TRANSFER, PAYMENT, WITHDRAWAL }
    public enum TransactionStatus { PENDING, COMPLETED, FAILED, REVERSED }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "transaction_ref", unique = true, nullable = false, length = 50)
    private String transactionRef;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false)
    private TransactionType transactionType;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(length = 3)
    private String currency = "INR";

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TransactionStatus status = TransactionStatus.PENDING;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 255)
    private String merchant;

    @Column(length = 100)
    private String category;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Explicit accessors so the IDE resolves them without Lombok processing
    public UUID getId()                       { return id; }
    public String getTransactionRef()         { return transactionRef; }
    public Account getAccount()               { return account; }
    public TransactionType getTransactionType(){ return transactionType; }
    public BigDecimal getAmount()             { return amount; }
    public String getCurrency()               { return currency; }
    public TransactionStatus getStatus()      { return status; }
    public String getDescription()            { return description; }
    public String getMerchant()               { return merchant; }
    public String getCategory()               { return category; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
}
