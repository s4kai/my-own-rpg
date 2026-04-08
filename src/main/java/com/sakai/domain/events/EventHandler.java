package com.sakai.domain.events;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakai.domain.exception.InvalidEventException;
import com.sakai.domain.models.core.GameState;
import com.sakai.domain.models.core.TurnSummary;

public abstract class EventHandler<T extends EventPayload> {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Class<T> clazz;

    protected EventHandler(Class<T> clazz) {
        this.clazz = clazz;
    }

    public void handle(GameEvent event, GameState state, TurnSummary summary){
        var payload = parse(event);
        validate(payload, state);
        apply(payload, state, summary);
    }

    public T parse(GameEvent rawEvent){
        return objectMapper.convertValue(rawEvent.getPayload(), clazz);
    }

    public abstract EventType getSupportedType();
    protected abstract void validate(T eventPayload, GameState state) throws InvalidEventException;
    protected abstract void apply(T eventPayload, GameState state, TurnSummary summary);
}