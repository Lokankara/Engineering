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
public class PersonalityClassificationResult {
    private String subjectId;
    private Map<String, Double> traitProfile;
    private Map<String, Double> typeMatches;
    private String primaryClassification;
    private String secondaryClassification;
    private Double classificationConfidence;
    private Map<String, String> psychologicalInsights;
    private DevelopmentRecommendations developmentRecommendations;
}
