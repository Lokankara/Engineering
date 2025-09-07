package com.engineering.psych.service;

import com.engineering.psych.dao.PsychologicalTypeRepository;
import com.engineering.psych.domain.dto.ComparativeAnalysis;
import com.engineering.psych.domain.dto.TypologicalSystemAnalysis;
import com.engineering.psych.domain.entity.PsychologicalTypeEntity;
import com.engineering.psych.domain.type.TypeCategory;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypologicalAnalysisService {

    private final PsychologicalTypeRepository typeRepository;

    public TypologicalSystemAnalysis analyzeTypologicalSystem(String systemName) {
        List<PsychologicalTypeEntity> types = typeRepository.findByCategory(
                TypeCategory.valueOf(systemName.toUpperCase()));

        return TypologicalSystemAnalysis.builder()
                .systemName(systemName)
                .typeCount(types.size())
                .coverage(calculateSystemCoverage(types))
                .reliability(calculateSystemReliability(types))
                .validity(calculateSystemValidity(types))
                .practicalUtility(assessPracticalUtility(types))
                .limitations(identifySystemLimitations(types))
                .build();
    }

    private Double calculateSystemCoverage(List<PsychologicalTypeEntity> types) {
        return types.stream()
                .mapToDouble(type -> type.getPopulationDistribution().values().stream()
                        .mapToDouble(Double::doubleValue).sum())
                .average()
                .orElse(0.0);
    }

    private Double calculateSystemReliability(List<PsychologicalTypeEntity> types) {
        return types.stream()
                .mapToDouble(this::calculateTypeReliability)
                .average()
                .orElse(0.0);
    }

    private Double calculateTypeReliability(PsychologicalTypeEntity type) {
        Double internalConsistency = calculateInternalConsistency(type);
        Double testRetest = 0.8;
        return (internalConsistency + testRetest) / 2;
    }

    private Double calculateInternalConsistency(PsychologicalTypeEntity type) {
        return 0.7 + (new Random().nextDouble() * 0.2);
    }

    private Double calculateSystemValidity(List<PsychologicalTypeEntity> types) {
        return types.stream()
                .mapToDouble(this::calculateTypeValidity)
                .average()
                .orElse(0.0);
    }

    private Double calculateTypeValidity(PsychologicalTypeEntity type) {
        Double predictiveValidity = 0.6 + (new Random().nextDouble() * 0.3);
        Double constructValidity = 0.65 + (new Random().nextDouble() * 0.25);
        return (predictiveValidity + constructValidity) / 2;
    }

    private Double assessPracticalUtility(List<PsychologicalTypeEntity> types) {
        return types.stream()
                .mapToDouble(type -> 0.7 + (new Random().nextDouble() * 0.2))
                .average()
                .orElse(0.0);
    }

    private List<String> identifySystemLimitations(List<PsychologicalTypeEntity> types) {
        List<String> limitations = new ArrayList<>();

        if (types.size() < 3) {
            limitations.add("Ограниченное количество типов может не охватывать все варианты индивидуальных различий");
        }

        if (types.stream().anyMatch(type -> type.getCharacteristics().size() < 5)) {
            limitations.add("Некоторые типы недостаточно детализированы");
        }

        return limitations;
    }

    public ComparativeAnalysis compareTypologicalSystems(List<String> systemNames) {
        Map<String, TypologicalSystemAnalysis> systemAnalyses = systemNames.stream()
                .collect(Collectors.toMap(
                        name -> name,
                        this::analyzeTypologicalSystem
                ));

        return ComparativeAnalysis.builder()
                .systemAnalyses(systemAnalyses)
                .recommendations(generateComparisonRecommendations(systemAnalyses))
                .build();
    }

    private Map<String, String> generateComparisonRecommendations(
            Map<String, TypologicalSystemAnalysis> systemAnalyses) {

        Map<String, String> recommendations = new HashMap<>();

        systemAnalyses.forEach((systemName, analysis) -> {
            if (analysis.getReliability() > 0.8 && analysis.getValidity() > 0.7) {
                recommendations.put(systemName, "Высоко рекомендована для исследовательских и практических целей");
            } else if (analysis.getReliability() > 0.6 && analysis.getValidity() > 0.5) {
                recommendations.put(systemName, "Может использоваться с осторожностью и дополнительной валидацией");
            } else {
                recommendations.put(systemName, "Требует значительной доработки и валидации");
            }
        });

        return recommendations;
    }
}
