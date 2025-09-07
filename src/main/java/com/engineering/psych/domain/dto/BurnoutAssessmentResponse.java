package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class BurnoutAssessmentResponse {
    private String operatorId;
    private Double riskLevel;
    private String recommendation;
    private Double stressLevel;
    private Double fatigueLevel;
    private Instant assessmentDate;
}
