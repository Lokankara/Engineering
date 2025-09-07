package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class OperatorEvaluation {
    private Map<String, Double> capabilities;
    private Map<String, String> recommendations;
    private Double overallScore;
}
