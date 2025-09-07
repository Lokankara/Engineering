package com.engineering.psych.service;

import com.engineering.psych.domain.dto.ActivityStandards;
import com.engineering.psych.domain.dto.DesignRequest;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class StandardsDevelopmentFactory {

    private final ReliabilityAssessmentService reliabilityAssessmentService;
    private final SafetyStandardCalculator safetyStandardCalculator;

    public ActivityStandards createActivityStandards(DesignRequest request) {
        return ActivityStandards.builder()
                .performanceStandards(definePerformanceStandards(request))
                .qualityStandards(defineQualityStandards(request))
                .timeStandards(defineTimeStandards(request))
                .safetyStandards(defineSafetyStandards(request))
                .ergonomicStandards(defineErgonomicStandards(request))
                .build();
    }

    private Map<String, Double> definePerformanceStandards(DesignRequest request) {
        double reliability = reliabilityAssessmentService.assessOperatorReliability(request);

        return Map.of(
                "min_success_rate", 0.85 * reliability,
                "max_error_rate", 0.05 * (1.0 - reliability),
                "target_efficiency", 0.9 * reliability,
                "availability_requirement", 0.95,
                "throughput_target", 100.0 * reliability
        );
    }

    private Map<String, String> defineQualityStandards(DesignRequest request) {
        double precision = reliabilityAssessmentService.assessPrecision(request);

        return Map.of(
                "accuracy", String.format("≥%.0f%%", 95.0 * precision),
                "completeness", String.format("≥%.0f%%", 98.0 * precision),
                "consistency", String.format("≥%.0f%%", 90.0 * precision),
                "reliability", String.format("≥%.0f%%", 99.0 * precision)
        );
    }

    private Map<String, Integer> defineTimeStandards(DesignRequest request) {
        return Map.of(
                "max_response_time", 5000,
                "avg_processing_time", 2000,
                "recovery_time", 3000,
                "decision_timeout", 10000
        );
    }

    private Map<String, String> defineSafetyStandards(DesignRequest request) {
        return safetyStandardCalculator.calculateSafetyStandards(request);
    }

    private Map<String, String> defineErgonomicStandards(DesignRequest request) {
        return Map.of(
                "workstation_layout", "ERGONOMIC_OPTIMAL",
                "display_requirements", "HIGH_CONTRAST_LARGE_FONT",
                "input_devices", "ADJUSTABLE_HEIGHT",
                "lighting_conditions", "GLARE_FREE_ADJUSTABLE",
                "noise_level", "BELOW_70_DB"
        );
    }
}

