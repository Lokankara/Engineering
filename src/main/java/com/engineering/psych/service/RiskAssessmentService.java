package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import org.springframework.stereotype.Service;

@Service
class RiskAssessmentService {

    public RiskLevel assessRiskLevel(DesignRequest request) {
        double riskScore = calculateRiskScore(request);

        if (riskScore > 0.8)
            return RiskLevel.CRITICAL;
        if (riskScore > 0.6)
            return RiskLevel.HIGH;
        if (riskScore > 0.4)
            return RiskLevel.MEDIUM;
        return RiskLevel.LOW;
    }

    private double calculateRiskScore(DesignRequest request) {
        double complexityRisk = assessComplexityRisk(request);
        double humanFactorRisk = assessHumanFactorRisk(request);
        double environmentalRisk = assessEnvironmentalRisk(request);

        return (complexityRisk + humanFactorRisk + environmentalRisk) / 3;
    }

    private double assessComplexityRisk(DesignRequest request) {
        return request.getFunctions().stream()
                .mapToDouble(func -> func.getComplexityLevel().getRiskFactor())
                .average()
                .orElse(0.0);
    }

    private double assessHumanFactorRisk(DesignRequest request) {
        double experienceFactor = 1.0 - (request.getOperator().getExperience() / 100.0);
        double stressTolerance =
                1.0 - request.getOperator().getPsychologicalCharacteristics().getOrDefault("stress_tolerance", 0.5);
        return (experienceFactor + stressTolerance) / 2;
    }

    private double assessEnvironmentalRisk(DesignRequest request) {
        String environment = request.getSystemContext().getOperationalEnvironment();
        return switch (environment) {
            case "HAZARDOUS" -> 0.8;
            case "DYNAMIC" -> 0.6;
            case "CONTROLLED" -> 0.3;
            default -> 0.4;
        };
    }
}

