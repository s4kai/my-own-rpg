package com.sakai.application.events.handlers.combat;

import com.sakai.domain.events.EventHandler;
import com.sakai.domain.events.EventType;
import com.sakai.application.events.payloads.HealPayload;
import com.sakai.domain.exception.InvalidEventException;
import com.sakai.domain.models.core.GameState;
import org.springframework.stereotype.Component;

@Component
public class HealReceivedHandler extends EventHandler<HealPayload> {
    public EventType getSupportedType() {
        return EventType.HEAL_RECEIVED;
    }

    public HealReceivedHandler() {
        super(HealPayload.class);
    }

    public void validate(HealPayload eventPayload, GameState state) throws InvalidEventException {

    }

    public void apply(HealPayload eventPayload, GameState state) {

    }
}
