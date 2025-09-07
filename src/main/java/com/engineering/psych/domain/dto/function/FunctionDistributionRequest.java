package com.engineering.psych.domain.dto.function;

import com.engineering.psych.domain.dto.HumanCapability;
import com.engineering.psych.domain.dto.MachineCapability;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FunctionDistributionRequest {
    private String scenarioId;
    private List<FunctionDescriptorRequest> functions;
    private List<HumanCapability> humans;
    private List<MachineCapability> machines;
    private double informationLatencyConstraint;
    private double redundancyPreference;
}
