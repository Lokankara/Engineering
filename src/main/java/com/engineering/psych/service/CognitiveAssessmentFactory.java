package com.engineering.psych.service;

import com.engineering.psych.domain.dto.ActivityComponent;
import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.type.CommunicationStyle;
import com.engineering.psych.domain.type.DecisionStyle;
import com.engineering.psych.domain.type.MotorSkillsLevel;
import com.engineering.psych.domain.type.ProcessingStrategy;
import com.engineering.psych.domain.type.SensoryChannel;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
class CognitiveAssessmentFactory {

    private final CognitiveModelingService cognitiveModelingService;

    public List<ActivityComponent> analyzeCognitiveComponents(DesignRequest request) {
        List<ActivityComponent> components = new ArrayList<>();

        components.add(createInformationReceptionComponent(request));
        components.add(createInformationProcessingComponent(request));
        components.add(createDecisionMakingComponent(request));
        components.add(createMotorActionsComponent(request));
        components.add(createCommunicationComponent(request));

        return components;
    }

    private ActivityComponent createInformationReceptionComponent(DesignRequest request) {
        Map<String, String> characteristics = Map.of(
                "primary_sensory_channel", determinePrimarySensoryChannel(request).name(),
                "information_capacity",
                String.format("%.2f", cognitiveModelingService.assessInformationCapacity(request)),
                "reception_speed", String.format("%.2f", cognitiveModelingService.assessReceptionSpeed(request)),
                "sensory_accuracy", String.format("%.2f", cognitiveModelingService.assessSensoryAccuracy(request))
        );

        return ActivityComponent.builder()
                .name("Information Reception")
                .characteristics(characteristics)
                .build();
    }

    private SensoryChannel determinePrimarySensoryChannel(DesignRequest request) {
        double visual = cognitiveModelingService.assessVisualCapacity(request);
        double auditory = cognitiveModelingService.assessAuditoryCapacity(request);
        double tactile = cognitiveModelingService.assessTactileCapacity(request);

        if (visual >= auditory && visual >= tactile)
            return SensoryChannel.VISUAL;
        if (auditory >= visual && auditory >= tactile)
            return SensoryChannel.AUDITORY;
        return SensoryChannel.TACTILE;
    }

    private ActivityComponent createInformationProcessingComponent(DesignRequest request) {
        Map<String, String> characteristics = Map.of(
                "working_memory_capacity", String.format("%.2f", cognitiveModelingService.assessWorkingMemory(request)),
                "processing_speed", String.format("%.2f", cognitiveModelingService.assessProcessingSpeed(request)),
                "pattern_recognition",
                String.format("%.2f", cognitiveModelingService.assessPatternRecognition(request)),
                "processing_strategy", determineProcessingStrategy(request).name()
        );

        return ActivityComponent.builder()
                .name("Information Processing")
                .characteristics(characteristics)
                .build();
    }

    private ProcessingStrategy determineProcessingStrategy(DesignRequest request) {
        double workingMemory = cognitiveModelingService.assessWorkingMemory(request);
        double processingSpeed = cognitiveModelingService.assessProcessingSpeed(request);

        if (workingMemory > 0.7 && processingSpeed > 0.7)
            return ProcessingStrategy.ANALYTICAL_SYNTHETIC;
        if (workingMemory > 0.7)
            return ProcessingStrategy.ANALYTICAL_DETAILED;
        if (processingSpeed > 0.7)
            return ProcessingStrategy.SYNTHETIC_HOLISTIC;
        return ProcessingStrategy.ADAPTIVE_MIXED;
    }

    private ActivityComponent createDecisionMakingComponent(DesignRequest request) {
        Map<String, String> characteristics = Map.of(
                "risk_tolerance", String.format("%.2f", cognitiveModelingService.assessRiskTolerance(request)),
                "uncertainty_handling",
                String.format("%.2f", cognitiveModelingService.assessUncertaintyHandling(request)),
                "decision_speed", String.format("%.2f", cognitiveModelingService.assessDecisionSpeed(request)),
                "decision_style", determineDecisionStyle(request).name()
        );

        return ActivityComponent.builder()
                .name("Decision Making")
                .characteristics(characteristics)
                .build();
    }

    private DecisionStyle determineDecisionStyle(DesignRequest request) {
        double riskTolerance = cognitiveModelingService.assessRiskTolerance(request);
        double uncertaintyHandling = cognitiveModelingService.assessUncertaintyHandling(request);

        if (riskTolerance > 0.7 && uncertaintyHandling > 0.7)
            return DecisionStyle.INTUITIVE_RAPID;
        if (riskTolerance > 0.7)
            return DecisionStyle.RISK_TAKING;
        if (uncertaintyHandling > 0.7)
            return DecisionStyle.ADAPTIVE_FLEXIBLE;
        return DecisionStyle.ANALYTICAL_CAREFUL;
    }

    private ActivityComponent createMotorActionsComponent(DesignRequest request) {
        Map<String, String> characteristics = Map.of(
                "reaction_time", String.format("%.2f", cognitiveModelingService.assessReactionTime(request)),
                "coordination", String.format("%.2f", cognitiveModelingService.assessCoordination(request)),
                "precision", String.format("%.2f", cognitiveModelingService.assessPrecision(request)),
                "motor_skills_level", determineMotorSkillsLevel(request).name()
        );

        return ActivityComponent.builder()
                .name("Motor Actions")
                .characteristics(characteristics)
                .build();
    }

    private MotorSkillsLevel determineMotorSkillsLevel(DesignRequest request) {
        double reactionTime = cognitiveModelingService.assessReactionTime(request);
        double coordination = cognitiveModelingService.assessCoordination(request);
        double precision = cognitiveModelingService.assessPrecision(request);
        double average = (reactionTime + coordination + precision) / 3;

        if (average > 0.8)
            return MotorSkillsLevel.EXPERT;
        if (average > 0.6)
            return MotorSkillsLevel.ADVANCED;
        if (average > 0.4)
            return MotorSkillsLevel.INTERMEDIATE;
        return MotorSkillsLevel.BEGINNER;
    }

    private ActivityComponent createCommunicationComponent(DesignRequest request) {
        Map<String, String> characteristics = Map.of(
                "verbal_communication",
                String.format("%.2f", cognitiveModelingService.assessVerbalCommunication(request)),
                "nonverbal_communication",
                String.format("%.2f", cognitiveModelingService.assessNonverbalCommunication(request)),
                "team_coordination", String.format("%.2f", cognitiveModelingService.assessTeamCoordination(request)),
                "communication_style", determineCommunicationStyle(request).name()
        );

        return ActivityComponent.builder()
                .name("Communication")
                .characteristics(characteristics)
                .build();
    }

    private CommunicationStyle determineCommunicationStyle(DesignRequest request) {
        double verbal = cognitiveModelingService.assessVerbalCommunication(request);
        double nonverbal = cognitiveModelingService.assessNonverbalCommunication(request);

        if (verbal > 0.7 && nonverbal > 0.7)
            return CommunicationStyle.BALANCED_EFFECTIVE;
        if (verbal > 0.7)
            return CommunicationStyle.VERBAL_EXPRESSIVE;
        if (nonverbal > 0.7)
            return CommunicationStyle.NONVERBAL_OBSERVANT;
        return CommunicationStyle.RESERVED_ANALYTICAL;
    }
}
