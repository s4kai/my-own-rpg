package com.sakai.infrastructure.ia;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakai.application.ai.ArtificialIntelligenceService;
import com.sakai.application.ai.DifficultyService;
import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.GameState;
import com.sakai.domain.models.story.Action;
import com.sakai.infrastructure.ia.prompt.PromptLoader;
import com.sakai.infrastructure.ia.prompt.PromptType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DifficultyServiceImpl implements DifficultyService {
    private final ArtificialIntelligenceService aiService;
    private final PromptLoader promptLoader;
    private final ObjectMapper mapper;

    @Override
    public ActionDifficulty askDifficulty(GameState state, Action playerAction) {
        String systemPrompt = promptLoader.load(PromptType.DIFFICULTY_SYSTEM);

        String userPrompt = promptLoader.loadAndFill(
            PromptType.DIFFICULTY_USER,
            createReplaceMap(state, playerAction)
        );

        String response = aiService.generateResponse(userPrompt, systemPrompt);

        try {
            return mapper.readValue(response, ActionDifficulty.class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter resposta da AI: " + response, e);
        }
    }

    private  Map<String, String> createReplaceMap(GameState state, Action playerAction) {
        Map<String, String> valuesToReplace = new HashMap<>();
        valuesToReplace.put("playerAction", playerAction.toString());
        valuesToReplace.put("gameState", state.toString());

        return valuesToReplace;
    }
}
