package com.banking.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "loanSummary")
public class LoanSummaryDto {

    @JacksonXmlElementWrapper(localName = "loans")
    @JacksonXmlProperty(localName = "loan")
    private List<LoanDto> loans;
    private double totalOutstanding;

    public LoanSummaryDto() {}

    public LoanSummaryDto(List<LoanDto> loans, double totalOutstanding) {
        this.loans = loans;
        this.totalOutstanding = totalOutstanding;
    }

    public List<LoanDto> getLoans() { return loans; }
    public void setLoans(List<LoanDto> loans) { this.loans = loans; }
    public double getTotalOutstanding() { return totalOutstanding; }
    public void setTotalOutstanding(double totalOutstanding) { this.totalOutstanding = totalOutstanding; }
}
