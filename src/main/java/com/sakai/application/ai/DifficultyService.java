package com.sakai.application.ai;

import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.GameState;
import com.sakai.domain.models.story.Action;

public interface DifficultyService {
    ActionDifficulty askDifficulty(GameState state, Action playerAction);
}
