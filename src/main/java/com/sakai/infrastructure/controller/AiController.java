package com.sakai.infrastructure.controller;

import com.sakai.infrastructure.dto.PromptDTO;
import com.sakai.infrastructure.ia.chatgpt.ChatGptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final ChatGptService chatGptService;

    @PostMapping
    public String generate(@RequestBody PromptDTO promptDTO){
        return  chatGptService.generateResponse(promptDTO.getPrompt(), "Voce é um assistente de IA");
    }
}
