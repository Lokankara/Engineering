package com.engineering.psych.domain.dto.simulation;

import com.engineering.psych.domain.dto.function.FunctionDescriptorRequest;
import com.engineering.psych.domain.dto.HumanCapability;
import com.engineering.psych.domain.dto.MachineCapability;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SimulationRequest {
    private String scenarioId;
    private FunctionDescriptorRequest function;
    private HumanCapability human;
    private MachineCapability machine;
    private int runs;
    private double noiseLevel;
}
