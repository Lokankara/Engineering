package com.engineering.psych.service;

import com.engineering.psych.domain.dto.SystemFunctionRequest;
import com.engineering.psych.domain.type.ComplexityLevel;
import org.springframework.stereotype.Service;

@Service
class ComplexityAssessmentService {

    public Double assessComplexity(SystemFunctionRequest function) {
        double complexity = 1.0;

        complexity += function.getResponsibilityWeight() * 0.3;
        complexity += function.getUncertaintyTolerance() * 0.2;
        complexity += function.getCreativityRequirement() * 0.25;

        return Math.min(complexity, 2.0);
    }

    public ComplexityLevel determineComplexityLevel(SystemFunctionRequest function) {
        double complexityScore = assessComplexity(function);

        if (complexityScore > 1.8) return ComplexityLevel.VERY_HIGH;
        if (complexityScore > 1.5) return ComplexityLevel.HIGH;
        if (complexityScore > 1.2) return ComplexityLevel.MEDIUM;
        return ComplexityLevel.LOW;
    }
}
