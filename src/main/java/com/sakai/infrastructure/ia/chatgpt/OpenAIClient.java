package com.sakai.infrastructure.ia.chatgpt;

import com.sakai.infrastructure.ia.chatgpt.dto.ChatRequest;
import com.sakai.infrastructure.ia.chatgpt.dto.ChatResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "openaiClient",
        url = "https://api.openai.com/v1",
        configuration = OpenAIFeignConfig.class  // <-- aqui só esse cliente usa a configuração
)
public interface OpenAIClient {

    @PostMapping("/chat/completions")
    ChatResponse createChatCompletion(
            @RequestBody ChatRequest request
    );
}