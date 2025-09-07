package com.engineering.psych.domain.dto;

import lombok.Data;

import java.util.Map;

@Data
public class OptimizationRequest {
    private SystemRequirements requirements;
    private Map<String, Boolean> principles;
}
