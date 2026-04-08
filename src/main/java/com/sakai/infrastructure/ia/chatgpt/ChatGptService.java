package com.sakai.infrastructure.ia.chatgpt;

import com.sakai.application.ai.ArtificialIntelligenceService;
import com.sakai.infrastructure.ia.chatgpt.dto.ChatMessage;
import com.sakai.infrastructure.ia.chatgpt.dto.ChatRequest;
import com.sakai.infrastructure.ia.chatgpt.dto.ChatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatGptService implements ArtificialIntelligenceService {
    private final OpenAIClient openAIClient;


    @Override
    public String generateResponse(String prompt, String systemPrompt) {

        var userPrompt = new ChatMessage("user", prompt);
        var configPrompt = new ChatMessage("system", systemPrompt);

        ChatRequest request = ChatRequest.builder()
                .model("gpt-5-nano")
                .messages(List.of(userPrompt, configPrompt))
                .build();


        ChatResponse response = openAIClient.createChatCompletion(request);

        response.getChoices().forEach(c ->
                System.out.println(c.getMessage().getContent())
        );

        return response.toString();
    }
}
