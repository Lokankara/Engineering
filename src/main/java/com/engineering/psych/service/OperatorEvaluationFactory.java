package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.OperatorEvaluation;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
class OperatorEvaluationFactory {

    private final CognitiveModelingService cognitiveModelingService;
    private final ReliabilityAssessmentService reliabilityAssessmentService;

    public OperatorEvaluation createOperatorEvaluation(DesignRequest operator) {
        return OperatorEvaluation.builder()
                .capabilities(assessCapabilities(operator))
                .recommendations(generateRecommendations(operator))
                .overallScore(calculateOverallScore(operator))
                .build();
    }

    private Map<String, Double> assessCapabilities(DesignRequest operator) {
        return Map.of(
                "information_processing", cognitiveModelingService.assessInformationProcessingSpeed(operator),
                "decision_making", cognitiveModelingService.assessDecisionMakingAbility(operator),
                "motor_skills", cognitiveModelingService.assessMotorSkills(operator),
                "communication", cognitiveModelingService.assessCommunicationSkills(operator),
                "reliability", reliabilityAssessmentService.assessOperatorReliability(operator),
                "stress_tolerance", cognitiveModelingService.assessStressTolerance(operator)
        );
    }

    private Map<String, String> generateRecommendations(DesignRequest operator) {
        Map<String, Double> capabilities = assessCapabilities(operator);
        Map<String, String> recommendations = new HashMap<>();

        if (capabilities.get("information_processing") < 0.6) {
            recommendations.put("information_processing",
                    "Develop information processing skills through cognitive training exercises");
        }

        if (capabilities.get("decision_making") < 0.6) {
            recommendations.put("decision_making",
                    "Practice decision-making in simulated environments with varying complexity");
        }

        if (capabilities.get("stress_tolerance") < 0.6) {
            recommendations.put("stress_tolerance",
                    "Implement stress management techniques and gradual exposure to high-pressure scenarios");
        }

        return recommendations;
    }

    private Double calculateOverallScore(DesignRequest operator) {
        Map<String, Double> capabilities = assessCapabilities(operator);

        double totalScore = capabilities.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        double experienceFactor = operator.getOperator().getExperience() / 100.0 * 0.2;

        return Math.min(totalScore + experienceFactor, 1.0);
    }
}
