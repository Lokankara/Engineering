package com.engineering.psych.service;


import com.engineering.psych.dao.PersonalityTraitRepository;
import com.engineering.psych.dao.PsychologicalTypeRepository;
import com.engineering.psych.domain.dto.DevelopmentRecommendations;
import com.engineering.psych.domain.dto.PersonalityClassificationRequest;
import com.engineering.psych.domain.dto.PersonalityClassificationResult;
import com.engineering.psych.domain.entity.PersonalityTraitEntity;
import com.engineering.psych.domain.entity.PsychologicalTypeEntity;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonalityClassificationService {

    private final PsychologicalTypeRepository typeRepository;
    private final PersonalityTraitRepository traitRepository;

    private Double calculateTypeMatchScore(PsychologicalTypeEntity type, Map<String, Double> traitProfile) {
        Double score = 0.0;
        int count = 0;

        for (Map.Entry<String, Double> characteristic : type.getCharacteristics().entrySet()) {
            Double subjectValue = traitProfile.get(characteristic.getKey());
            if (subjectValue != null) {
                score += 1 - Math.abs(subjectValue - characteristic.getValue());
                count++;
            }
        }

        return count > 0 ? score / count : 0.0;
    }

    public PersonalityClassificationResult classifyPersonality(PersonalityClassificationRequest request) {
        PersonalityClassificationResult result = PersonalityClassificationResult.builder()
                .subjectId(request.getSubjectId())
                .traitProfile(analyzeTraitProfile(request))
                .typeMatches(calculateTypeMatches(request))
                .build();

        determinePrimaryClassification(result);
        calculateClassificationConfidence(result);
        generatePsychologicalInsights(result, request);
        generateDevelopmentRecommendations(result, request);

        return result;
    }

    private Map<String, Double> analyzeTraitProfile(PersonalityClassificationRequest request) {
        Map<String, Double> traitProfile = new HashMap<>();

        List<PersonalityTraitEntity> allTraits = traitRepository.findAll();

        for (PersonalityTraitEntity trait : allTraits) {
            Double measuredValue = request.getTraitMeasurements().get(trait.getName());
            if (measuredValue != null) {
                Double normalizedValue = normalizeTraitValue(measuredValue, trait);
                traitProfile.put(trait.getName(), normalizedValue);
            }
        }

        return traitProfile;
    }

    private Double normalizeTraitValue(Double rawValue, PersonalityTraitEntity trait) {
        return (rawValue - trait.getMinValue()) / (trait.getMaxValue() - trait.getMinValue());
    }

    private Map<String, Double> calculateTypeMatches(PersonalityClassificationRequest request) {
        Map<String, Double> typeMatches = new HashMap<>();
        List<PsychologicalTypeEntity> allTypes = typeRepository.findAll();

        for (PsychologicalTypeEntity type : allTypes) {
            Double matchScore = calculateTypeMatchScore(type, request);
            typeMatches.put(type.getName(), matchScore);
        }

        return typeMatches.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    private Double calculateTypeMatchScore(PsychologicalTypeEntity type, PersonalityClassificationRequest request) {
        Double score = 0.0;
        int count = 0;

        for (Map.Entry<String, Double> characteristic : type.getCharacteristics().entrySet()) {
            Double subjectValue = request.getTraitMeasurements().get(characteristic.getKey());
            if (subjectValue != null) {
                Double normalizedValue = normalizeTraitValue(subjectValue,
                        traitRepository.findByName(characteristic.getKey()));
                score += Math.abs(normalizedValue - characteristic.getValue());
                count++;
            }
        }

        return count > 0 ? 1 - (score / count) : 0.0;
    }

    private void determinePrimaryClassification(PersonalityClassificationResult result) {
        Optional<Map.Entry<String, Double>> primaryMatch = result.getTypeMatches().entrySet().stream()
                .max(Map.Entry.comparingByValue());

        if (primaryMatch.isPresent() && primaryMatch.get().getValue() > 0.7) {
            result.setPrimaryClassification(primaryMatch.get().getKey());

            Optional<Map.Entry<String, Double>> secondaryMatch = result.getTypeMatches().entrySet().stream()
                    .filter(e -> !e.getKey().equals(primaryMatch.get().getKey()))
                    .max(Map.Entry.comparingByValue());

            secondaryMatch.ifPresent(entry -> result.setSecondaryClassification(entry.getKey()));
        } else {
            result.setPrimaryClassification("Mixed/Undifferentiated");
        }
    }

    private void calculateClassificationConfidence(PersonalityClassificationResult result) {
        Double confidence = result.getTypeMatches().values().stream()
                .max(Double::compare)
                .orElse(0.0) * 0.7;

        Double consistency = calculateProfileConsistency(result.getTraitProfile());
        confidence += consistency * 0.3;

        result.setClassificationConfidence(confidence);
    }

    private Double calculateProfileConsistency(Map<String, Double> traitProfile) {
        List<PersonalityTraitEntity> traits = traitRepository.findAll();
        Double inconsistencyScore = 0.0;
        int correlationCount = 0;

        for (PersonalityTraitEntity trait : traits) {
            for (Map.Entry<String, Double> correlation : trait.getCorrelations().entrySet()) {
                Double traitValue = traitProfile.get(trait.getName());
                Double correlatedValue = traitProfile.get(correlation.getKey());

                if (traitValue != null && correlatedValue != null) {
                    Double expectedDifference = 1 - Math.abs(correlation.getValue());
                    Double actualDifference = Math.abs(traitValue - correlatedValue);
                    inconsistencyScore += Math.abs(actualDifference - expectedDifference);
                    correlationCount++;
                }
            }
        }

        return correlationCount > 0 ? 1 - (inconsistencyScore / correlationCount) : 1.0;
    }

    private void generatePsychologicalInsights(PersonalityClassificationResult result,
            PersonalityClassificationRequest request) {
        Map<String, String> insights = new HashMap<>();

        insights.put("cognitive_pattern", analyzeCognitivePatterns(request));
        insights.put("developmental_stage", assessDevelopmentalStage(request));
        insights.put("conflict_areas", identifyPotentialConflicts(result));
        insights.put("strengths", identifyStrengths(result));

        result.setPsychologicalInsights(insights);
    }

    private String analyzeCognitivePatterns(PersonalityClassificationRequest request) {
        Double analyticalScore = request.getCognitiveScores().getOrDefault("analytical_thinking", 0.5);
        Double syntheticScore = request.getCognitiveScores().getOrDefault("synthetic_thinking", 0.5);

        if (analyticalScore > 0.7 && syntheticScore < 0.4) {
            return "Преобладает аналитический стиль мышления с детализацией и дифференциацией";
        } else if (syntheticScore > 0.7 && analyticalScore < 0.4) {
            return "Преобладает синтетический стиль мышления с интеграцией и обобщением";
        } else {
            return "Сбалансированный когнитивный стиль с элементами анализа и синтеза";
        }
    }


    private String assessDevelopmentalStage(PersonalityClassificationRequest request) {
        Integer age = Integer.parseInt(request.getBiographicalData().getOrDefault("age", "30"));

        if (age < 12)
            return "Детская стадия развития";
        else if (age < 18)
            return "Подростковая стадия развития";
        else if (age < 35)
            return "Ранняя взрослость";
        else if (age < 50)
            return "Зрелая взрослость";
        else
            return "Поздняя взрослость";
    }

    private String identifyPotentialConflicts(PersonalityClassificationResult result) {
        List<String> conflicts = new ArrayList<>();

        if (result.getTraitProfile().get("rationality") > 0.8 &&
                result.getTraitProfile().get("emotionality") > 0.7) {
            conflicts.add("Конфликт между рациональным и эмоциональным компонентами");
        }

        if (result.getTraitProfile().get("introversion") > 0.7 &&
                result.getPrimaryClassification().contains("Social")) {
            conflicts.add("Противоречие между интроверсией и социальной ориентацией");
        }

        return conflicts.isEmpty() ? "Минимальные внутренние конфликты" :
                String.join("; ", conflicts);
    }

    private String identifyStrengths(PersonalityClassificationResult result) {
        List<String> strengths = new ArrayList<>();

        if (result.getTraitProfile().get("adaptability") > 0.7) {
            strengths.add("Высокая адаптивность");
        }
        if (result.getTraitProfile().get("resilience") > 0.7) {
            strengths.add("Психологическая устойчивость");
        }
        if (result.getTraitProfile().get("creativity") > 0.7) {
            strengths.add("Творческий потенциал");
        }

        return strengths.isEmpty() ? "Сбалансированный профиль сильных сторон" :
                String.join(", ", strengths);
    }

    private void generateDevelopmentRecommendations(PersonalityClassificationResult result,
            PersonalityClassificationRequest request) {
        DevelopmentRecommendations recommendations = DevelopmentRecommendations.builder()
                .cognitiveDevelopment(generateCognitiveRecommendations(result))
                .emotionalDevelopment(generateEmotionalRecommendations(result))
                .socialDevelopment(generateSocialRecommendations(result))
                .professionalGuidance(generateProfessionalRecommendations(result))
                .build();

        result.setDevelopmentRecommendations(recommendations);
    }

    private Map<String, String> generateCognitiveRecommendations(PersonalityClassificationResult result) {
        Map<String, String> recommendations = new HashMap<>();

        if (result.getTraitProfile().get("analytical_thinking") < 0.4) {
            recommendations.put("analytical_skills", "Развитие аналитического мышления через решение логических задач");
        }
        if (result.getTraitProfile().get("synthetic_thinking") < 0.4) {
            recommendations.put("synthetic_skills", "Развитие системного мышления через изучение комплексных систем");
        }

        return recommendations;
    }

    private Map<String, String> generateEmotionalRecommendations(PersonalityClassificationResult result) {
        Map<String, String> recommendations = new HashMap<>();

        if (result.getTraitProfile().get("emotional_regulation") < 0.5) {
            recommendations.put("emotional_regulation", "Техники mindfulness и эмоциональной саморегуляции");
        }
        if (result.getTraitProfile().get("empathy") < 0.5) {
            recommendations.put("empathy_development",
                    "Развитие эмпатии через активное слушание и перспективное принятие");
        }

        return recommendations;
    }

    private Map<String, String> generateSocialRecommendations(PersonalityClassificationResult result) {
        Map<String, String> recommendations = new HashMap<>();

        if (result.getTraitProfile().get("communication_skills") < 0.5) {
            recommendations.put("communication", "Тренинг коммуникативных навыков и assertiveness");
        }
        if (result.getTraitProfile().get("teamwork") < 0.5) {
            recommendations.put("teamwork", "Участие в групповых проектах и коллаборативной деятельности");
        }

        return recommendations;
    }

    private Map<String, String> generateProfessionalRecommendations(PersonalityClassificationResult result) {
        Map<String, String> recommendations = new HashMap<>();

        if (result.getPrimaryClassification().contains("Theoretical")) {
            recommendations.put("career_path", "Научно-исследовательская деятельность, аналитика");
        } else if (result.getPrimaryClassification().contains("Social")) {
            recommendations.put("career_path", "Педагогика, психология, социальная работа");
        } else if (result.getPrimaryClassification().contains("Artistic")) {
            recommendations.put("career_path", "Творческие профессии, дизайн, искусство");
        }

        return recommendations;
    }
}
