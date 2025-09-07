package com.engineering.psych.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CostParameters {
    private Double acquisitionCost;
    private Double installationCost;
    private Double operationalCost;
    private Double maintenanceCost;
    private Double upgradeCost;
    private Double trainingCost;
    private Double lifecycleCost;
    private Map<String, Double> costBreakdown;
}
