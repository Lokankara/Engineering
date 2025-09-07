package com.engineering.psych.service;

import java.util.Map;

public interface ITrainingOptimizationService {
    Map<String, Object> evaluateAndPlan(String operatorId, String skill, Map<String, Object> metrics);
}
