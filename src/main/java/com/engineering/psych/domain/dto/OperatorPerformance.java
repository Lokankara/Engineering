package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OperatorPerformance {
    private String operatorId;
    private Double informationProcessingTime;
    private Double decisionMakingQuality;
    private Double motorActionsEfficiency;
    private Double communicationEffectiveness;
    private Double errorRate;
    private Double overallPerformance;
}
