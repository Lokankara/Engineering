package com.engineering.psych.domain.dto;

import lombok.Data;

import java.util.Map;

@Data
public class TaskAnalysisRequest {
    private String taskId;
    private String operatorId;
    private String description;
    private Map<String, Object> telemetry;
}
