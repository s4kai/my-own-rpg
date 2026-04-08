package com.sakai.application.events.payloads;

import com.sakai.domain.events.EventPayload;

public record HealPayload(
        String targetId,
        int amount
) implements EventPayload { }
