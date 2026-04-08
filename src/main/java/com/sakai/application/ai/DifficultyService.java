package com.sakai.application.ai;

import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.GameState;

public interface DifficultyService {
    ActionDifficulty askDifficulty(GameState state, String playerAction);
}
