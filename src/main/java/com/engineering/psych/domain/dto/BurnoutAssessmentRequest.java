package com.engineering.psych.domain.dto;

import lombok.Data;

import java.util.Map;

@Data
public class BurnoutAssessmentRequest {
    private String operatorId;
    private String assessmentType;
    private Map<String, String> signals;
}
