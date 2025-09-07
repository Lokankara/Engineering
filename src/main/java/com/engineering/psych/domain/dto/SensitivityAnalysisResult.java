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
public class SensitivityAnalysisResult {
    private ModelPerformance baseModelPerformance;
    private Map<String, Double> parameterSensitivity;
    private Map<String, Double> robustnessAssessment;
    private Map<String, Double> stabilityAnalysis;
}
