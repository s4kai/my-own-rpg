package com.sakai.domain.models.core;

import com.sakai.domain.models.story.Quest;
import com.sakai.domain.models.story.StoryEvent;
import com.sakai.domain.models.characters.Player;

import java.util.List;

public class GameState {
    private String context;
    private Localization localization;
    private Quest mainQuest;
    private Quest actualQuest;
    private StoryEvent actualEvent;
    private List<StoryEvent> history;
    private List<Player> players;
}
