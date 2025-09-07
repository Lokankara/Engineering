package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class ModelComparisonResult {
    private Map<String, ModelPerformance> modelComparisons;
    private String bestModel;
    private Map<String, String> recommendations;
}
