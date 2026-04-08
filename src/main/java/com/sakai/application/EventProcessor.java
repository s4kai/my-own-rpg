package com.sakai.application;

import com.sakai.domain.events.EventHandler;
import com.sakai.domain.events.EventPayload;
import com.sakai.domain.events.EventType;
import com.sakai.domain.events.GameEvent;
import com.sakai.domain.models.core.GameState;
import com.sakai.domain.models.core.TurnSummary;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EventProcessor {
    private final Map<EventType, EventHandler<? extends EventPayload>> handlers = new HashMap<>();

    public EventProcessor(List<EventHandler<? extends EventPayload>> handlerList) {
        handlerList.forEach(handler -> handlers.put(handler.getSupportedType(), handler));
    }

    public void process(GameEvent event, GameState state, TurnSummary summary) {
        var handler = handlers.get(event.getType());

        if (handler == null) {
           throw new IllegalStateException("No handler for event type: " + event.getType());
        }

        handler.handle(event, state, summary);
    }
}