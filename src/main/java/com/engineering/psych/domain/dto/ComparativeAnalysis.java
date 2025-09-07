package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class ComparativeAnalysis {
    private Map<String, TypologicalSystemAnalysis> systemAnalyses;
    private Map<String, String> recommendations;
}
