package com.engineering.psych.domain.dto.function;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class FunctionDescriptorRequest {
    private String functionId;
    private String name;
    private double requiredCognitiveLoad;
    private double requiredMotorPrecision;
    private double requiredPerceptionQuality;
    private double requiredDecisionAccuracy;
    private double informationVolumePerSecond;
    private boolean safetyCritical;
    private Responsibility responsibility;
    private List<String> inputModalities;
    private List<String> outputModalities;
}
