package com.banking.dto;

import com.banking.entity.Account;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@JacksonXmlRootElement(localName = "account")
public class AccountDto {

    private String  accountId;
    private String  accountNumber;
    private String  accountType;
    private double  balance;
    private String  currency;
    private boolean active;
    private String  createdAt;

    public static AccountDto from(Account a) {
        return AccountDto.builder()
                .accountId(a.getId().toString())
                .accountNumber(a.getAccountNumber())
                .accountType(a.getAccountType().name())
                .balance(a.getBalance().doubleValue())
                .currency(a.getCurrency())
                .active(a.isActive())
                .createdAt(a.getCreatedAt().toString())
                .build();
    }
}
