package com.engineering.psych.service;

import com.engineering.psych.domain.dto.ActivityAlgorithm;
import com.engineering.psych.domain.dto.ActivityComponent;
import com.engineering.psych.domain.dto.ActivityStandards;
import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.OperationStep;
import com.engineering.psych.domain.dto.OperatorEvaluation;
import com.engineering.psych.domain.dto.TrainingRequirements;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ActivityDesignService {

    private final CognitiveAssessmentFactory cognitiveAssessmentFactory;
    private final OperationAlgorithmFactory operationAlgorithmFactory;
    private final StandardsDevelopmentFactory standardsDevelopmentFactory;
    private final TrainingRequirementsFactory trainingRequirementsFactory;
    private final OperatorEvaluationFactory operatorEvaluationFactory;

    public ActivityAlgorithm designActivityAlgorithm(DesignRequest request) {
        return ActivityAlgorithm.builder()
                .components(analyzeActivityStructure(request))
                .operationAlgorithms(designOperationAlgorithms(request))
                .standards(developActivityStandards(request))
                .trainingRequirements(developTrainingRequirements(request))
                .build();
    }

    public OperatorEvaluation evaluateOperatorCapabilities(DesignRequest operator) {
        return operatorEvaluationFactory.createOperatorEvaluation(operator);
    }

    private List<ActivityComponent> analyzeActivityStructure(DesignRequest request) {
        return cognitiveAssessmentFactory.analyzeCognitiveComponents(request);
    }

    private Map<String, List<OperationStep>> designOperationAlgorithms(DesignRequest request) {
        return operationAlgorithmFactory.createOperationAlgorithms(request);
    }

    private ActivityStandards developActivityStandards(DesignRequest request) {
        return standardsDevelopmentFactory.createActivityStandards(request);
    }

    private TrainingRequirements developTrainingRequirements(DesignRequest request) {
        return trainingRequirementsFactory.createTrainingRequirements(request);
    }
}
