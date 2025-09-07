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
class ModelDiagnostics {
    private Map<String, Double> residualAnalysis;
    private Map<String, Double> influenceMeasures;
    private Map<String, Double> multicollinearityDiagnostics;
    private Map<String, Double> normalityTests;
}
