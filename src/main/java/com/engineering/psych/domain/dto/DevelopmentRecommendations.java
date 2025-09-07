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
public class DevelopmentRecommendations {
    private Map<String, String> cognitiveDevelopment;
    private Map<String, String> emotionalDevelopment;
    private Map<String, String> socialDevelopment;
    private Map<String, String> professionalGuidance;
}
