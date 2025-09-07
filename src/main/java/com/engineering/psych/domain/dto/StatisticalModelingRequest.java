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
public class StatisticalModelingRequest {
    private String datasetId;
    private ModelType modelType;
    private String dependentVariable;
    private Map<String, String> independentVariables;
    private EstimationMethod estimationMethod;
    private Map<String, Double> priorParameters;
    private Integer numberOfIterations;
    private Double convergenceCriterion;
}
