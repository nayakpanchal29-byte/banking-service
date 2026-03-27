package com.banking.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@JacksonXmlRootElement(localName = "aiQuery")
public class AIQueryRequestDto {

    @NotBlank
    private String customerId;

    @NotBlank
    private String message;

    private List<ChatMessageDto> chatHistory;

    public AIQueryRequestDto() {}

    public AIQueryRequestDto(String customerId, String message, List<ChatMessageDto> chatHistory) {
        this.customerId = customerId;
        this.message = message;
        this.chatHistory = chatHistory;
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public List<ChatMessageDto> getChatHistory() { return chatHistory; }
    public void setChatHistory(List<ChatMessageDto> chatHistory) { this.chatHistory = chatHistory; }
}
