package com.sakai.application.events.payloads;

import com.sakai.domain.events.EventPayload;
import lombok.Data;

public record DamagePayload(
    String targetId,
    int amount,
    String damageType,
    String isCritical
) implements EventPayload { }
