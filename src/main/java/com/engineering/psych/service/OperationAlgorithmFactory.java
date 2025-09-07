package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.OperationStep;
import com.engineering.psych.domain.dto.SystemFunctionRequest;
import com.engineering.psych.domain.type.OperationStepType;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
class OperationAlgorithmFactory {

    private final CognitiveModelingService cognitiveModelingService;
    private final TimeEstimationService timeEstimationService;

    public Map<String, List<OperationStep>> createOperationAlgorithms(DesignRequest request) {
        Map<String, List<OperationStep>> algorithms = new HashMap<>();

        for (SystemFunctionRequest function : request.getFunctions()) {
            algorithms.put(function.getName(), createOperationAlgorithm(request, function));
        }

        return algorithms;
    }

    private List<OperationStep> createOperationAlgorithm(DesignRequest request, SystemFunctionRequest function) {
        List<OperationStep> steps = new ArrayList<>();

        steps.add(createInitializationStep(request, function));
        steps.add(createInformationGatheringStep(request, function));
        steps.add(createProcessingStep(request, function));
        steps.add(createDecisionMakingStep(request, function));
        steps.add(createActionStep(request, function));
        steps.add(createVerificationStep(request, function));

        return steps;
    }

    private OperationStep createInitializationStep(DesignRequest request, SystemFunctionRequest function) {
        return OperationStep.builder()
                .type(OperationStepType.INITIALIZATION)
                .description("Prepare for function execution: " + function.getName())
                .estimatedTime(timeEstimationService.estimateInitializationTime(request, function))
                .parameters(Map.of("complexity", function.getComplexityLevel().name()))
                .build();
    }

    private OperationStep createInformationGatheringStep(DesignRequest request, SystemFunctionRequest function) {
        return OperationStep.builder()
                .type(OperationStepType.INFORMATION_GATHERING)
                .description("Collect required information for: " + function.getName())
                .estimatedTime(timeEstimationService.estimateInformationGatheringTime(request, function))
                .parameters(Map.of("sources", String.valueOf(function.getInformationSources())))
                .build();
    }

    private OperationStep createProcessingStep(DesignRequest request, SystemFunctionRequest function) {
        return OperationStep.builder()
                .type(OperationStepType.PROCESSING)
                .description("Process information and analyze for: " + function.getName())
                .estimatedTime(timeEstimationService.estimateProcessingTime(request, function))
                .parameters(Map.of("processing_intensity", function.getProcessingIntensity().name()))
                .build();
    }

    private OperationStep createDecisionMakingStep(DesignRequest request, SystemFunctionRequest function) {
        return OperationStep.builder()
                .type(OperationStepType.DECISION_MAKING)
                .description("Make decisions for: " + function.getName())
                .estimatedTime(timeEstimationService.estimateDecisionMakingTime(request, function))
                .parameters(Map.of("decision_complexity", function.getDecisionComplexity().name()))
                .build();
    }

    private OperationStep createActionStep(DesignRequest request, SystemFunctionRequest function) {
        return OperationStep.builder()
                .type(OperationStepType.ACTION)
                .description("Execute actions for: " + function.getName())
                .estimatedTime(timeEstimationService.estimateActionTime(request, function))
                .parameters(Map.of("action_type", function.getActionType().name()))
                .build();
    }

    private OperationStep createVerificationStep(DesignRequest request, SystemFunctionRequest function) {
        return OperationStep.builder()
                .type(OperationStepType.VERIFICATION)
                .description("Verify results for: " + function.getName())
                .estimatedTime(timeEstimationService.estimateVerificationTime(request, function))
                .parameters(Map.of("verification_level", function.getVerificationLevel().name()))
                .build();
    }
}
