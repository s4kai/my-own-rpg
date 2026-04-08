package com.sakai.application.ai;

import java.io.IOException;

public interface ArtificialIntelligenceService {
    String generateResponse(String prompt, String systemPrompt);
}
