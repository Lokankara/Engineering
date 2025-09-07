package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TypologicalSystemAnalysis {
    private String systemName;
    private Integer typeCount;
    private Double coverage;
    private Double reliability;
    private Double validity;
    private Double practicalUtility;
    private List<String> limitations;
}
