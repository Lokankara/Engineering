package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HumanCapability {
    private String operatorId;
    private double attention;
    private double workingMemoryCapacity;
    private double decisionAccuracy;
    private double motorPrecision;
    private double perceptionQuality;
    private double fatigueResistance;
    private double satisfactionIndex;
    private double maxCognitiveLoad;
}
