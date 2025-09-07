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
public class SystemContext {
    private String systemType;
    private String operationalEnvironment;
    private Map<String, Double> performanceRequirements;
    private Map<String, Double> safetyRequirements;
}
