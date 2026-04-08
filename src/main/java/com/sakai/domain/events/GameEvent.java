package com.sakai.domain.events;

import lombok.Data;

import java.util.Map;

@Data
public class GameEvent {
    private EventType type;
    private Map<String, Object> payload;
}
