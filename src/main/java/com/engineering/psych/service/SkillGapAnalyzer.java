package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Service
@RequiredArgsConstructor
class SkillGapAnalyzer {

    private final CognitiveModelingService cognitiveModelingService;

    public Map<String, Integer> identifySkillGaps(DesignRequest request) {
        Map<String, Integer> gaps = new java.util.HashMap<>();

        double technicalSkills = request.getOperator().getSkills().getOrDefault("technical", 5) / 10.0;
        double decisionMaking = cognitiveModelingService.assessDecisionMakingAbility(request);
        double communication = cognitiveModelingService.assessCommunicationSkills(request);
        double stressTolerance = cognitiveModelingService.assessStressTolerance(request);

        if (technicalSkills < 0.6)
            gaps.put("technical_skills", 3);
        if (decisionMaking < 0.6)
            gaps.put("decision_making", 2);
        if (communication < 0.6)
            gaps.put("communication", 2);
        if (stressTolerance < 0.6)
            gaps.put("stress_management", 1);

        return gaps;
    }
}
