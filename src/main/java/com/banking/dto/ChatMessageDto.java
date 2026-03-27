package com.banking.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@JacksonXmlRootElement(localName = "chatMessage")
public class ChatMessageDto {
    private String role;     // "human" or "assistant"
    private String content;
}
