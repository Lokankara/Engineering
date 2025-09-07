package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.TrainingRequirements;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TrainingRequirementsFactory {

    private final SkillGapAnalyzer skillGapAnalyzer;
    private final TrainingMethodSelector trainingMethodSelector;
    private final CertificationLevelDefiner certificationLevelDefiner;

    public TrainingRequirements createTrainingRequirements(DesignRequest request) {
        return TrainingRequirements.builder()
                .skillGaps(skillGapAnalyzer.identifySkillGaps(request))
                .trainingHours(calculateTrainingHours(request))
                .certificationLevels(certificationLevelDefiner.defineCertificationLevels(request))
                .evaluationCriteria(defineEvaluationCriteria(request))
                .trainingMethods(trainingMethodSelector.selectTrainingMethods(request))
                .build();
    }

    private Map<String, Integer> calculateTrainingHours(DesignRequest request) {
        Map<String, Integer> skillGaps = skillGapAnalyzer.identifySkillGaps(request);
        Map<String, Integer> trainingHours = new java.util.HashMap<>();

        skillGaps.forEach((skill, gapLevel) -> {
            int baseHours = switch (skill) {
                case "technical_skills" -> 40;
                case "decision_making" -> 30;
                case "communication" -> 20;
                case "stress_management" -> 25;
                default -> 15;
            };
            trainingHours.put(skill, baseHours * gapLevel);
        });

        return trainingHours;
    }

    private Map<String, Double> defineEvaluationCriteria(DesignRequest request) {
        return Map.of(
                "passing_score", 0.8,
                "practical_exam", 0.7,
                "theory_exam", 0.75,
                "simulation_performance", 0.85
        );
    }
}
