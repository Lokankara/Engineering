package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.TrainingMethod;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class TrainingRequirements {
    private Map<String, Integer> skillGaps;
    private Map<String, Integer> trainingHours;
    private Map<String, String> certificationLevels;
    private Map<String, Double> evaluationCriteria;
    private Map<TrainingMethod, String> trainingMethods;
}
