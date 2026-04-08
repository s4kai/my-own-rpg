package com.sakai.infrastructure.ia.chatgpt;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAIFeignConfig {

    @Value("${ai.chatgpt.key}")
    private String openaiKey;

    @Bean
    public RequestInterceptor openAIRequestInterceptor() {
        return template -> {
            template.header("Authorization", "Bearer " + openaiKey);
            template.header("Content-Type", "application/json");
        };
    }
}