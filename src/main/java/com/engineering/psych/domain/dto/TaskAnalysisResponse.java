package com.engineering.psych.domain.dto;

import lombok.Data;

@Data
public class TaskAnalysisResponse {
    private String taskId;
    private Double cognitiveLoadScore;
    private Double errorPronenessScore;
}
