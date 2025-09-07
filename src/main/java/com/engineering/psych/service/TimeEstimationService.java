package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.SystemFunctionRequest;
import com.engineering.psych.domain.entity.*;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TimeEstimationService {

    private final CognitiveModelingService cognitiveModelingService;
    private final ComplexityAssessmentService complexityAssessmentService;

    public Integer estimateInitializationTime(DesignRequest request, SystemFunctionRequest function) {
        double baseTime = 30.0;
        double experienceFactor = 1.0 - (request.getOperator().getExperience() / 100.0) * 0.5;
        double complexityFactor = complexityAssessmentService.assessComplexity(function);
        return (int) (baseTime * experienceFactor * complexityFactor);
    }

    public Integer estimateInformationGatheringTime(DesignRequest request, SystemFunctionRequest function) {
        double baseTime = 60.0;
        double informationProcessingFactor = cognitiveModelingService.assessInformationProcessingSpeed(request);
        double complexityFactor = complexityAssessmentService.assessComplexity(function);
        return (int) (baseTime * (1.0 - informationProcessingFactor * 0.3) * complexityFactor);
    }

    public Integer estimateProcessingTime(DesignRequest request, SystemFunctionRequest function) {
        double baseTime = 45.0;
        double processingSpeed = cognitiveModelingService.assessProcessingSpeed(request);
        double complexityFactor = complexityAssessmentService.assessComplexity(function);
        return (int) (baseTime * (1.0 - processingSpeed * 0.4) * complexityFactor);
    }

    public Integer estimateDecisionMakingTime(DesignRequest request, SystemFunctionRequest function) {
        double baseTime = 35.0;
        double decisionSpeed = cognitiveModelingService.assessDecisionSpeed(request);
        double complexityFactor = complexityAssessmentService.assessComplexity(function);
        return (int) (baseTime * (1.0 - decisionSpeed * 0.3) * complexityFactor);
    }

    public Integer estimateActionTime(DesignRequest request, SystemFunctionRequest function) {
        double baseTime = 25.0;
        double motorSkills = cognitiveModelingService.assessMotorSkills(request);
        double complexityFactor = complexityAssessmentService.assessComplexity(function);
        return (int) (baseTime * (1.0 - motorSkills * 0.5) * complexityFactor);
    }

    public Integer estimateVerificationTime(DesignRequest request, SystemFunctionRequest function) {
        double baseTime = 20.0;
        double attention = request.getOperator().getSkills().getOrDefault("attention", 5) / 10.0;
        double complexityFactor = complexityAssessmentService.assessComplexity(function);
        return (int) (baseTime * (1.0 - attention * 0.4) * complexityFactor);
    }

    public Integer estimateTotalOperationTime(DesignRequest request, SystemFunctionRequest function) {
        return estimateInitializationTime(request, function) +
                estimateInformationGatheringTime(request, function) +
                estimateProcessingTime(request, function) +
                estimateDecisionMakingTime(request, function) +
                estimateActionTime(request, function) +
                estimateVerificationTime(request, function);
    }
}
