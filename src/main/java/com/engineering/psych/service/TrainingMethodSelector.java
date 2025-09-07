package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.type.TrainingMethod;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import java.util.Map;

@Service
@RequiredArgsConstructor
class TrainingMethodSelector {

    private final CognitiveModelingService cognitiveModelingService;

    public Map<TrainingMethod, String> selectTrainingMethods(DesignRequest request) {
        Map<TrainingMethod, String> methods = new java.util.HashMap<>();
        String learningStyle = cognitiveModelingService.assessLearningStyle(request);

        switch (learningStyle) {
            case "VISUAL":
                methods.put(TrainingMethod.VISUAL_SIMULATIONS, "Primary visual learning method");
                methods.put(TrainingMethod.DIAGRAMS_DEMONSTRATIONS, "Supplementary visual aids");
                break;
            case "AUDITORY":
                methods.put(TrainingMethod.VERBAL_INSTRUCTIONS, "Primary auditory learning method");
                methods.put(TrainingMethod.GROUP_DISCUSSIONS, "Interactive auditory practice");
                break;
            default:
                methods.put(TrainingMethod.HANDS_ON_PRACTICE, "Primary kinesthetic learning method");
                methods.put(TrainingMethod.PHYSICAL_SIMULATIONS, "Practical physical simulations");
        }

        return methods;
    }
}
