package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class ActivityAlgorithm {
    private List<ActivityComponent> components;
    private Map<String, List<OperationStep>> operationAlgorithms;
    private ActivityStandards standards;
    private TrainingRequirements trainingRequirements;
}
