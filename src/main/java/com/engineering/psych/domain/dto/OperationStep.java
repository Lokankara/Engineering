package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.OperationStepType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OperationStep {
    private OperationStepType type;
    private String description;
    private Integer estimatedTime;
    private Map<String, String> parameters;
}
