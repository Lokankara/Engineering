package com.engineering.psych.domain.dto.simulation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SimulationResult {
    private String scenarioId;
    private double averageTaskTime;
    private double averageErrorRate;
    private double stdDevTaskTime;
    private double stdDevErrorRate;
    private double efficiencyScore;
    private List<SimulationIteration> iterations;
    private double averagePerformance;
    private double systemEffectiveness;

    public void addIteration(SimulationIteration iteration) {
        iterations.add(iteration);
    }
}
