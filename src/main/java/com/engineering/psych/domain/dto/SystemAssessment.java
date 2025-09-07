package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.AssessmentType;
import com.engineering.psych.domain.type.OverallRating;
import com.engineering.psych.domain.type.ValidationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemAssessment {
    private String assessmentId;
    private String systemDesignId;
    private AssessmentType assessmentType;
    private Map<String, Double> performanceMetrics;
    private Map<String, Double> safetyMetrics;
    private Map<String, Double> reliabilityMetrics;
    private Map<String, Double> usabilityMetrics;
    private Map<String, Double> efficiencyMetrics;
    private OverallRating overallRating;
    private ValidationStatus validationStatus;
}
