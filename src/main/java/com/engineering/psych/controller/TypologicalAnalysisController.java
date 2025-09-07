package com.engineering.psych.controller;

import com.engineering.psych.service.TypologicalAnalysisService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/typological-analysis")
@RequiredArgsConstructor
public class TypologicalAnalysisController {

    private final TypologicalAnalysisService analysisService;

    @GetMapping("/analyze-system/{systemName}")
    public Object analyzeTypologicalSystem(@PathVariable String systemName) {
        return analysisService.analyzeTypologicalSystem(systemName);
    }

    @PostMapping("/compare-systems")
    public Object compareTypologicalSystems(@RequestBody List<String> systemNames) {
        return analysisService.compareTypologicalSystems(systemNames);
    }
}
