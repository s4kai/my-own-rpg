package com.sakai.application.events.handlers.combat;

import com.sakai.domain.events.EventHandler;
import com.sakai.domain.events.EventType;
import com.sakai.application.events.payloads.DamagePayload;
import com.sakai.domain.exception.InvalidEventException;
import com.sakai.domain.models.core.GameState;
import org.springframework.stereotype.Component;

@Component
public class DamageDealtHandler extends EventHandler<DamagePayload> {
    public DamageDealtHandler(){
        super(DamagePayload.class);
    }

    @Override
    public EventType getSupportedType() {
        return EventType.DAMAGE_DEALT;
    }

    @Override
    public void validate(DamagePayload payload, GameState state) throws InvalidEventException {
        if (payload.amount() < 0) throw new InvalidEventException("Dano negativo detectado!");
    }

    @Override
    public void apply(DamagePayload payload, GameState state) {

    }
}
