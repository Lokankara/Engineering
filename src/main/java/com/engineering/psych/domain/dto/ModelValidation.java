package com.engineering.psych.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class ModelValidation {
    private Double crossValidationScore;
    private Map<String, Double> trainingPerformance;
    private Map<String, Double> testPerformance;
    private Map<String, Double> predictiveAccuracy;
}
