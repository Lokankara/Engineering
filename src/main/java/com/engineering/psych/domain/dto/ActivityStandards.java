package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class ActivityStandards {
    private Map<String, Double> performanceStandards;
    private Map<String, String> qualityStandards;
    private Map<String, Integer> timeStandards;
    private Map<String, String> safetyStandards;
    private Map<String, String> ergonomicStandards;
}
