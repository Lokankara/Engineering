package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.dto.simulation.SimulationResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemEvaluationRequest {
    private SystemDesign systemDesign;
    private SimulationResult simulationResult;
}
