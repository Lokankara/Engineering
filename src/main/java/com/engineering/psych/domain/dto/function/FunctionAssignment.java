package com.engineering.psych.domain.dto.function;

import com.engineering.psych.domain.type.FunctionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FunctionAssignment {
    private Long functionId;
    private FunctionType functionType;
    private Double humanEffectiveness;
    private Double weight;
    private Double machineEffectiveness;
    private Double collaborationLevel;
}
