package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.HumanCapability;
import com.engineering.psych.domain.dto.MachineCapability;
import com.engineering.psych.domain.dto.function.FunctionDescriptorRequest;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReliabilityAssessmentService {

    private final CognitiveModelingService cognitiveModelingService;

    public Double assessCombinedReliability(FunctionDescriptorRequest function, HumanCapability human,
            MachineCapability machine, double hFallback, double mFallback) {
        double humanScore = human != null
                ? Math.min(human.getAttention() * 0.2
                + human.getDecisionAccuracy() * 0.3
                + human.getMotorPrecision() * 0.2
                + human.getPerceptionQuality() * 0.2
                + human.getFatigueResistance() * 0.1, 1.0)
                : hFallback;

        double machineScore = machine != null
                ? Math.min(machine.getDecisionAccuracy() * 0.3
                + machine.getActuatorPrecision() * 0.25
                + machine.getSensorQuality() * 0.2
                + machine.getProcessingThroughput() / Math.max(machine.getMaxThroughput(), 1) * 0.15
                + machine.getAvailability() * 0.1, 1.0)
                : mFallback;

        return switch (function.getResponsibility()) {
            case HUMAN -> humanScore;
            case MACHINE -> machineScore;
            default -> 0.5 * humanScore + 0.5 * machineScore;
        };
    }

    public double assessOperatorReliability(DesignRequest request) {
        double baseReliability = 0.7;
        double experienceFactor = request.getOperator().getExperience() / 100.0 * 0.2;
        double attentionFactor = request.getOperator().getSkills().getOrDefault("attention", 5) / 10.0 * 0.1;
        double cognitiveFactor = cognitiveModelingService.assessCognitiveReliability(request);

        return Math.min(baseReliability + experienceFactor + attentionFactor + cognitiveFactor, 1.0);
    }

    public double assessPrecision(DesignRequest request) {
        double basePrecision = 0.7;
        double attentionFactor = request.getOperator().getSkills().getOrDefault("attention", 5) / 10.0 * 0.2;
        double motorPrecision = cognitiveModelingService.assessPrecision(request);

        return Math.min(basePrecision + attentionFactor + motorPrecision, 1.0);
    }
}
