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
public class PersonalityClassificationRequest {
    private String subjectId;
    private Map<String, Double> traitMeasurements;
    private Map<String, Double> valueAssessments;
    private Map<String, Double> cognitiveScores;
    private Map<String, String> biographicalData;
    private ClassificationApproach approach;
}
