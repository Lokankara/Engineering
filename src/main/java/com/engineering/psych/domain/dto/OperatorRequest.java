package com.engineering.psych.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OperatorRequest {
    private String id;
    private String name;
    private Integer age;
    private Integer experience;
    private Map<String, Integer> skills;
    private Map<String, Double> psychologicalCharacteristics;
}
