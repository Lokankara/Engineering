package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.entity.Operator;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class CognitiveModelingService {

    private final Random random = new Random();

    public double assessVisualCapacity(Operator operator) {
        double baseCapacity = 0.7;
        double experienceFactor = operator.getExperience() / 100.0 * 0.2;
        return Math.min(baseCapacity + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessAuditoryCapacity(Operator operator) {
        double baseCapacity = 0.6;
        double experienceFactor = operator.getExperience() / 100.0 * 0.15;
        return Math.min(baseCapacity + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }


    public double assessReceptionSpeedOperator(Operator operator) {
        double baseSpeed = 1.0;
        double attentionFactor = operator.getSkills().getOrDefault("attention", 5) / 10.0;
        double perceptionFactor = operator.getPsychologicalCharacteristics().getOrDefault("perception", 0.5);
        double fatigueFactor = 1.0 - operator.getPsychologicalCharacteristics().getOrDefault("fatigue", 0.0) * 0.3;
        double stressFactor = 1.0 - operator.getPsychologicalCharacteristics().getOrDefault("stress", 0.5) * 0.2;

        return baseSpeed * attentionFactor * perceptionFactor * fatigueFactor * stressFactor;
    }

    public double assessInformationCapacity(DesignRequest request) {
        double baseCapacity = 100.0;
        double attentionFactor = request.getOperator().getSkills().getOrDefault("attention", 5) / 10.0;
        double workingMemoryFactor = request.getOperator().getSkills().getOrDefault("working_memory", 5) / 10.0;
        return baseCapacity * attentionFactor * workingMemoryFactor;
    }

    public double assessTactileCapacity(DesignRequest operator) {
        double baseCapacity = 0.5;
        double experienceFactor = operator.getOperator().getExperience() / 100.0 * 0.1;
        return Math.min(baseCapacity + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessReceptionSpeed(DesignRequest operator) {
        double baseSpeed = 0.65;
        double ageFactor = 1.0 - (operator.getOperator().getAge() - 25) / 100.0 * 0.2;
        return Math.min(baseSpeed * ageFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessSensoryAccuracy(DesignRequest operator) {
        double baseAccuracy = 0.75;
        double experienceFactor = operator.getOperator().getExperience() / 100.0 * 0.15;
        return Math.min(baseAccuracy + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessPatternRecognition(DesignRequest operator) {
        double baseRecognition = 0.6;
        double analyticalFactor = operator.getOperator().getSkills().getOrDefault("analytical", 5) / 10.0 * 0.25;
        return Math.min(baseRecognition + analyticalFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessUncertaintyHandling(DesignRequest operator) {
        double baseHandling = 0.55;
        double adaptabilityFactor = operator.getOperator().getSkills().getOrDefault("adaptability", 5) / 10.0 * 0.25;
        return Math.min(baseHandling + adaptabilityFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessDecisionSpeed(DesignRequest operator) {
        double baseSpeed = 0.6;
        double experienceFactor = operator.getOperator().getExperience() / 100.0 * 0.2;
        return Math.min(baseSpeed + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessCoordination(DesignRequest operator) {
        double baseCoordination = 0.65;
        double motorSkillsFactor = operator.getOperator().getSkills().getOrDefault("motor", 5) / 10.0 * 0.25;
        return Math.min(baseCoordination + motorSkillsFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessPrecision(Operator operator) {
        double basePrecision = 0.7;
        double attentionFactor = operator.getSkills().getOrDefault("attention", 5) / 10.0 * 0.2;
        return Math.min(basePrecision + attentionFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessVerbalCommunication(DesignRequest operator) {
        double baseVerbal = 0.6;
        double communicationFactor = operator.getOperator().getSkills().getOrDefault("communication", 5) / 10.0 * 0.3;
        return Math.min(baseVerbal + communicationFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessNonverbalCommunication(DesignRequest operator) {
        double baseNonverbal = 0.55;
        double observationFactor = operator.getOperator().getSkills().getOrDefault("observation", 5) / 10.0 * 0.25;
        return Math.min(baseNonverbal + observationFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessTeamCoordination(DesignRequest operator) {
        double baseCoordination = 0.6;
        double teamworkFactor = operator.getOperator().getSkills().getOrDefault("teamwork", 5) / 10.0 * 0.3;
        return Math.min(baseCoordination + teamworkFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessStressTolerance(DesignRequest operator) {
        double baseTolerance = 0.6;
        double resilienceFactor =
                operator.getOperator().getPsychologicalCharacteristics().getOrDefault("resilience", 0.5) * 0.3;
        return Math.min(baseTolerance + resilienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessVisualCapacity(DesignRequest request) {
        double baseCapacity = 0.7;
        double experienceFactor = request.getOperator().getExperience() / 100.0 * 0.2;
        return Math.min(baseCapacity + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessAuditoryCapacity(DesignRequest request) {
        double baseCapacity = 0.6;
        double experienceFactor = request.getOperator().getExperience() / 100.0 * 0.15;
        return Math.min(baseCapacity + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessInformationProcessingSpeed(DesignRequest request) {
        return (assessWorkingMemory(request) + assessProcessingSpeed(request)) / 2;
    }

    public double assessDecisionMakingAbility(DesignRequest request) {
        return (assessRiskTolerance(request) + assessUncertaintyHandling(request) + assessDecisionSpeed(request)) / 3;
    }

    public double assessMotorSkills(DesignRequest request) {
        return (assessReactionTime(request) + assessCoordination(request) + assessPrecision(request)) / 3;
    }

    public double assessCommunicationSkills(DesignRequest request) {
        return (assessVerbalCommunication(request) + assessNonverbalCommunication(request) +
                assessTeamCoordination(request)) / 3;
    }

    public double assessCognitiveReliability(DesignRequest request) {
        double consistency = assessConsistency(request);
        double attention = request.getOperator().getSkills().getOrDefault("attention", 5) / 10.0;
        return (consistency + attention) / 2;
    }

    public String assessLearningStyle(DesignRequest request) {
        double visual = assessVisualCapacity(request);
        double auditory = assessAuditoryCapacity(request);

        if (visual >= auditory)
            return "VISUAL";
        return "AUDITORY";
    }

    public double assessWorkingMemory(DesignRequest request) {
        double baseMemory = 0.7;
        double cognitiveFactor = request.getOperator().getSkills().getOrDefault("cognitive", 5) / 10.0 * 0.2;
        return Math.min(baseMemory + cognitiveFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessProcessingSpeed(DesignRequest request) {
        double baseSpeed = 0.65;
        double experienceFactor = request.getOperator().getExperience() / 100.0 * 0.2;
        return Math.min(baseSpeed + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessRiskTolerance(DesignRequest request) {
        double baseTolerance = 0.5;
        double personalityFactor =
                request.getOperator().getPsychologicalCharacteristics().getOrDefault("risk_taking", 0.5) * 0.3;
        return Math.min(baseTolerance + personalityFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessReactionTime(DesignRequest request) {
        double baseTime = 0.7;
        double ageFactor = 1.0 - (request.getOperator().getAge() - 25) / 100.0 * 0.15;
        return Math.min(baseTime * ageFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessPrecision(DesignRequest request) {
        double basePrecision = 0.7;
        double attentionFactor = request.getOperator().getSkills().getOrDefault("attention", 5) / 10.0 * 0.2;
        return Math.min(basePrecision + attentionFactor + random.nextDouble() * 0.1, 1.0);
    }

    public double assessConsistency(DesignRequest request) {
        double baseConsistency = 0.75;
        double experienceFactor = request.getOperator().getExperience() / 100.0 * 0.15;
        return Math.min(baseConsistency + experienceFactor + random.nextDouble() * 0.1, 1.0);
    }
}
