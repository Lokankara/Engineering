package com.engineering.psych.controller;

import com.engineering.psych.service.StatisticalAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistical-analysis")
@RequiredArgsConstructor
public class StatisticalAnalysisController {

    private final StatisticalAnalysisService analysisService;

    @PostMapping("/compare-models")
    public Object compareStatisticalModels(@RequestBody List<String> modelIds) {
        return analysisService.compareStatisticalModels(modelIds);
    }

    @PostMapping("/sensitivity-analysis/{modelId}")
    public Object performSensitivityAnalysis(@PathVariable String modelId,
            @RequestBody Map<String, Double> parameterVariations) {
        return analysisService.performSensitivityAnalysis(modelId, parameterVariations);
    }
}
