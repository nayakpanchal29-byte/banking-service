package com.banking.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "loans")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "loan_ref", unique = true, nullable = false, length = 50)
    private String loanRef;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "loan_type", length = 50)
    private String loanType;   // HOME, PERSONAL, AUTO, EDUCATION

    @Column(name = "principal_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal principalAmount;

    @Column(name = "outstanding_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal outstandingAmount;

    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;

    @Column(name = "tenure_months", nullable = false)
    private Integer tenureMonths;

    @Column(name = "emi_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal emiAmount;

    @Column(name = "next_emi_date")
    private LocalDateTime nextEmiDate;

    @Column(length = 30)
    private String status = "ACTIVE";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public UUID getId()                      { return id; }
    public String getLoanRef()               { return loanRef; }
    public Customer getCustomer()            { return customer; }
    public String getLoanType()              { return loanType; }
    public BigDecimal getPrincipalAmount()   { return principalAmount; }
    public BigDecimal getOutstandingAmount() { return outstandingAmount; }
    public BigDecimal getInterestRate()      { return interestRate; }
    public Integer getTenureMonths()         { return tenureMonths; }
    public BigDecimal getEmiAmount()         { return emiAmount; }
    public LocalDateTime getNextEmiDate()    { return nextEmiDate; }
    public String getStatus()                { return status; }
    public LocalDateTime getCreatedAt()      { return createdAt; }
}
