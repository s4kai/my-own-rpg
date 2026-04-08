package com.sakai.application;

import com.sakai.domain.models.core.GameState;
import org.springframework.stereotype.Service;

@Service
public class GameStateContainer {
    private GameState currentState;

    public GameStateContainer() {
        this.currentState = new GameState();
    }

    public GameState getState() {
        return currentState;
    }

    public void updateState(GameState newState) {
        this.currentState = newState;
    }
}