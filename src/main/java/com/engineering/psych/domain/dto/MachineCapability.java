package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MachineCapability {
    private String systemId;
    private String systemName;
    private double processingThroughput;
    private double sensorQuality;
    private double actuatorPrecision;
    private double decisionAccuracy;
    private double availability;
    private double responseLatency;
    private double maxThroughput;
}
