package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.ActionType;
import com.engineering.psych.domain.type.ComplexityLevel;
import com.engineering.psych.domain.type.DecisionComplexity;
import com.engineering.psych.domain.type.ProcessingIntensity;
import com.engineering.psych.domain.type.VerificationLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemFunctionRequest {
    private String name;
    private String description;
    private Double humanCapabilityScore;
    private Double machineCapabilityScore;
    private Double performanceWeight;
    private Double informationExchangeWeight;
    private Double responsibilityWeight;
    private Double satisfactionWeight;
    private Double creativityRequirement;
    private Double uncertaintyTolerance;
    private Double automationDegree;
    private ComplexityLevel complexityLevel;
    private ActionType actionType;
    private DecisionComplexity decisionComplexity;
    private ProcessingIntensity processingIntensity;
    private VerificationLevel verificationLevel;
    private Integer informationSources;
}
