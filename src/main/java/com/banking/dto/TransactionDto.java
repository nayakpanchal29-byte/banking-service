package com.banking.dto;

import com.banking.entity.Transaction;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@JacksonXmlRootElement(localName = "transaction")
public class TransactionDto {

    private String transactionId;
    private String transactionRef;
    private String type;
    private double amount;
    private String currency;
    private String status;
    private String description;
    private String merchant;
    private String category;
    private String createdAt;

    public static TransactionDto from(Transaction t) {
        return TransactionDto.builder()
                .transactionId(t.getId().toString())
                .transactionRef(t.getTransactionRef())
                .type(t.getTransactionType().name())
                .amount(t.getAmount().doubleValue())
                .currency(t.getCurrency())
                .status(t.getStatus().name())
                .description(t.getDescription())
                .merchant(t.getMerchant())
                .category(t.getCategory())
                .createdAt(t.getCreatedAt().toString())
                .build();
    }
}
