package com.engineering.psych.controller;

import com.engineering.psych.domain.dto.PersonalityClassificationRequest;
import com.engineering.psych.domain.dto.PersonalityClassificationResult;
import com.engineering.psych.service.PersonalityClassificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequestMapping("/api/personality-classification")
@RequiredArgsConstructor
public class PersonalityClassificationController {

    private final PersonalityClassificationService classificationService;

    @PostMapping("/analyze")
    public PersonalityClassificationResult analyzePersonality(
            @RequestBody PersonalityClassificationRequest request) {
        return classificationService.classifyPersonality(request);
    }

    @GetMapping("/types")
    public List<String> getAvailableTypologicalSystems() {
        return List.of("Jungian", "BigFive", "Enneagram", "MyersBriggs", "Spranger");
    }
}
