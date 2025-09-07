package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.MachineType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MachineSystemRequest {
    private String systemId;
    private String systemName;
    private String description;
    private MachineType machineType;
    private PerformanceCharacteristics performanceCharacteristics;
    private CostParameters costParameters;
    private Map<String, String> compatibilityMatrix;
    private Map<String, Double> capabilityScores;
    private Map<String, String> configurationParameters;
}
