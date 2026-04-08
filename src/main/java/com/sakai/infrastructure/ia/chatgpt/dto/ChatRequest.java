package com.sakai.infrastructure.ia.chatgpt.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class ChatRequest {
    private String model;
    private List<ChatMessage> messages;
    private int n;
    private Float temperature;
}
