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
class EstimationMethod {
    private Boolean useMaximumLikelihood;
    private Boolean useLeastSquares;
    private Boolean useMethodOfMoments;
    private Boolean useBayesianEstimation;
    private Map<String, Double> methodParameters;
}
