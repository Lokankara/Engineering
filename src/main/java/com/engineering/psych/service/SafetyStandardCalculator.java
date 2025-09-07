package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Service
@RequiredArgsConstructor
class SafetyStandardCalculator {

    private final RiskAssessmentService riskAssessmentService;

    public Map<String, String> calculateSafetyStandards(DesignRequest request) {
        RiskLevel riskLevel = riskAssessmentService.assessRiskLevel(request);

        return Map.of(
                "risk_level", riskLevel.name(),
                "safety_margin", determineSafetyMargin(riskLevel),
                "emergency_procedures", "REQUIRED",
                "safety_certification", "MANDATORY",
                "risk_assessment", determineAssessmentFrequency(riskLevel)
        );
    }

    private String determineSafetyMargin(RiskLevel riskLevel) {
        return switch (riskLevel) {
            case LOW -> "STANDARD";
            case MEDIUM -> "HIGH";
            case HIGH -> "VERY_HIGH";
            case CRITICAL -> "MAXIMUM";
        };
    }

    private String determineAssessmentFrequency(RiskLevel riskLevel) {
        return switch (riskLevel) {
            case LOW -> "ANNUAL";
            case MEDIUM -> "SEMI_ANNUAL";
            case HIGH -> "QUARTERLY";
            case CRITICAL -> "MONTHLY";
        };
    }
}
