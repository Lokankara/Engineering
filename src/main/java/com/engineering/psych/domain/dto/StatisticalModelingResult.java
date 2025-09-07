package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.ModelType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatisticalModelingResult {
    private String modelId;
    private ModelType modelType;
    private Map<String, Double> parameterEstimates;
    private Map<String, Double> standardErrors;
    private Map<String, Double> confidenceIntervals;
    private Map<String, Double> goodnessOfFitMetrics;
    private Map<String, Double> hypothesisTestResults;
    private ModelDiagnostics modelDiagnostics;
    private ModelValidation modelValidation;
}
