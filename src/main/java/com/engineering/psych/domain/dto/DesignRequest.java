package com.engineering.psych.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DesignRequest {
    private OperatorRequest operator;
    private List<SystemFunctionRequest> functions;
    private SystemContext systemContext;
}
