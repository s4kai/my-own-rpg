package com.sakai.application;

import com.sakai.application.ai.DifficultyService;
import com.sakai.application.ai.NarrativeService;
import com.sakai.domain.events.GameEvent;
import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.ActionResult;
import com.sakai.domain.models.story.Action;
import com.sakai.domain.models.core.GameState;
import com.sakai.domain.models.core.TurnSummary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {
    private final DifficultyService difficultService;
    private final NarrativeService narrativeService;
    private final EventProcessor eventProcessor;
    private final GameStateContainer gameStateContainer;
    private final ActionResultService resultService;

    void gameLoop(String playerAction){
        GameState currentState = gameStateContainer.getState();

        Action action = new Action(playerAction);
        ActionDifficulty difficulty = difficultService.askDifficulty(currentState, action);
        ActionResult result = resultService.calculate(difficulty, currentState);

        action.setDifficulty(difficulty);
        action.setResult(result);

        List<GameEvent> rawEvents = narrativeService.askForEvents(
            action,
            currentState
        );

        executeTurn(rawEvents, currentState);
    }

    void executeTurn(List<GameEvent> events, GameState currentState){
        var turnSummary = new TurnSummary();

        for (GameEvent event : events) {
            eventProcessor.process(
                    event,
                    currentState,
                    turnSummary
            );
        }

        gameStateContainer.updateState(currentState);
    }
}
