package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MachinePerformance {
    private String machineId;
    private String systemName;
    private Double reliabilityScore;
    private Double availabilityScore;
    private Double efficiencyScore;
    private Double processingSpeed;
    private Double accuracy;
    private Double uptime;
}
