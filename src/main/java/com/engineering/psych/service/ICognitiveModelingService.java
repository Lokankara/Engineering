package com.engineering.psych.service;


import com.engineering.psych.domain.entity.Operator;

import java.util.Map;

public interface ICognitiveModelingService {
    Map<String, Double> buildCognitiveModel(String operatorId, Map<String, Object> inputs);

    double assessVisualCapacity(Operator operator);

    double assessAuditoryCapacity(Operator operator);

    char[] assessReceptionSpeed(Operator operator);
}
