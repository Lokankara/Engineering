package com.engineering.psych.domain.dto.simulation;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SimulationParameters {
    private int iterations;
    private int duration;
    private boolean includeStressFactors;
    private boolean includeFatigueEffects;
    private boolean includeHumanErrors;
    private Long randomSeed;
}
