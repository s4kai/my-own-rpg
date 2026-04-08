package com.sakai.infrastructure.ia.prompt;

import lombok.Getter;

@Getter
public enum PromptType {
    // Dificuldade
    DIFFICULTY_SYSTEM("prompts/difficulty/system.txt"),
    DIFFICULTY_USER("prompts/difficulty/user_template.txt"),

    // Eventos/Narrador
    EVENT_SYSTEM("prompts/events/system.txt"),
    EVENT_USER("prompts/events/user_template.txt");

    private final String path;

    PromptType(String path) {
        this.path = path;
    }
}