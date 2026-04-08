package com.sakai.application.ai;

import com.sakai.domain.events.GameEvent;
import com.sakai.domain.models.story.Action;
import com.sakai.domain.models.core.GameState;

import java.util.List;

public interface NarrativeService {
    List<GameEvent> askForEvents(Action action, GameState state);
}
