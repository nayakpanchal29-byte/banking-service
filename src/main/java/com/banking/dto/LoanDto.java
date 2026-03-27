package com.banking.dto;

import com.banking.entity.Loan;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@JacksonXmlRootElement(localName = "loan")
public class LoanDto {

    private String loanId;
    private String loanRef;
    private String loanType;
    private double principalAmount;
    private double outstandingAmount;
    private double interestRate;
    private int    tenureMonths;
    private double emiAmount;
    private String nextEmiDate;
    private String status;

    public static LoanDto from(Loan l) {
        return LoanDto.builder()
                .loanId(l.getId().toString())
                .loanRef(l.getLoanRef())
                .loanType(l.getLoanType())
                .principalAmount(l.getPrincipalAmount().doubleValue())
                .outstandingAmount(l.getOutstandingAmount().doubleValue())
                .interestRate(l.getInterestRate().doubleValue())
                .tenureMonths(l.getTenureMonths())
                .emiAmount(l.getEmiAmount().doubleValue())
                .nextEmiDate(l.getNextEmiDate() != null ? l.getNextEmiDate().toString() : null)
                .status(l.getStatus())
                .build();
    }
}
