package com.engineering.psych.controller;

import com.engineering.psych.domain.dto.function.FunctionDistributionRequest;
import com.engineering.psych.domain.dto.function.FunctionDistributionResult;
import com.engineering.psych.domain.dto.OptimizationRequest;
import com.engineering.psych.domain.dto.SystemRequirements;
import com.engineering.psych.service.FunctionDistributionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/function-distribution")
@RequiredArgsConstructor
public class FunctionDistributionController {

    private final FunctionDistributionService distributionService;

    @PostMapping("/calculate")
    public FunctionDistributionResult calculateDistribution(
            @RequestBody SystemRequirements requirements) {
        return distributionService.distributeFunctions(requirements);
    }

    @PostMapping("/optimize")
    public FunctionDistributionResult optimizeDistribution(
            @RequestBody OptimizationRequest request) {
        return distributionService.distributeFunctions(request.getRequirements());
    }

    @PostMapping("/distribute")
    @Operation(summary = "Distribute functions between human and machine")
    public FunctionDistributionResult distribute(@RequestBody FunctionDistributionRequest request) {
        return distributionService.distributeFunctions(request);
    }
}
