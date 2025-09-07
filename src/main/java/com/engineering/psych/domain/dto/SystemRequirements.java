package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.entity.Operator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SystemRequirements {
    private List<SystemFunctionRequest> functions;
    private List<Operator> operators;
    private List<MachineSystem> machines;
    private Map<String, Double> constraints;
}
