package com.sakai.infrastructure.ia;

import com.sakai.application.ai.DifficultyService;
import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.GameState;
import org.springframework.stereotype.Service;

@Service
public class DifficultyServiceImpl implements DifficultyService {
    @Override
    public ActionDifficulty askDifficulty(GameState state, String playerAction) {
        return null;
    }
}
