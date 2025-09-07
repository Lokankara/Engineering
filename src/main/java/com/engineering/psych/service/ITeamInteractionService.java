package com.engineering.psych.service;

import java.util.Map;

public interface ITeamInteractionService {
    Map<String, Double> analyzeTeamInteraction(String teamId, Map<String, Object> context);
}
