package com.banking.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "transactionList")
public class TransactionListDto {

    @JacksonXmlElementWrapper(localName = "transactions")
    @JacksonXmlProperty(localName = "transaction")
    private List<TransactionDto> transactions;
    private int count;

    public TransactionListDto() {}

    public TransactionListDto(List<TransactionDto> transactions, int count) {
        this.transactions = transactions;
        this.count = count;
    }

    public List<TransactionDto> getTransactions() { return transactions; }
    public void setTransactions(List<TransactionDto> transactions) { this.transactions = transactions; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
}
