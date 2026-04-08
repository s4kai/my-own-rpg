package com.sakai.infrastructure.ia;

import com.sakai.application.ai.NarrativeService;
import com.sakai.domain.events.GameEvent;
import com.sakai.domain.models.core.GameState;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class NarrativeServiceImpl implements NarrativeService {
    @Override
    public List<GameEvent> askForEvents(GameState state, String playerAction, boolean success, int dice) {
        return List.of();
    }
}
