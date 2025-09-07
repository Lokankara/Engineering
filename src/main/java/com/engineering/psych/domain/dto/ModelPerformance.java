package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ModelPerformance {
    private Double aic;
    private Double bic;
    private Double rSquared;
    private Double adjustedRSquared;
    private Double predictiveAccuracy;
}
