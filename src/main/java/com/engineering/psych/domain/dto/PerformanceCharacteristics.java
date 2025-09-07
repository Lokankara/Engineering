package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.WorkloadLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class PerformanceCharacteristics {
    private Double processingSpeed;
    private Double memoryCapacity;
    private Double storageCapacity;
    private Double throughputCapacity;
    private Double responseTime;
    private Double accuracy;
    private Double precision;
    private Double scalabilityFactor;
    private Map<WorkloadLevel, Double> performanceMetrics;
}
