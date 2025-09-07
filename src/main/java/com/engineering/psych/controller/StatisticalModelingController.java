package com.engineering.psych.controller;

import com.engineering.psych.domain.dto.StatisticalModelingRequest;
import com.engineering.psych.domain.dto.StatisticalModelingResult;
import com.engineering.psych.service.StatisticalModelingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/statistical-modeling")
@RequiredArgsConstructor
public class StatisticalModelingController {

    private final StatisticalModelingService modelingService;

    @PostMapping("/create-model")
    public StatisticalModelingResult createStatisticalModel(@RequestBody StatisticalModelingRequest request) {
        return modelingService.createStatisticalModel(request);
    }

    @GetMapping("/model-types")
    public List<String> getAvailableModelTypes() {
        return Arrays.asList("LINEAR_REGRESSION", "LOGISTIC_REGRESSION", "MULTILEVEL_MODEL",
                "FACTOR_ANALYSIS", "STRUCTURAL_EQUATION_MODEL", "TIME_SERIES", "SURVIVAL_ANALYSIS");
    }
}
