package com.engineering.psych.service;

import com.engineering.psych.dao.StatisticalModelRepository;
import com.engineering.psych.domain.dto.ModelComparisonResult;
import com.engineering.psych.domain.dto.ModelPerformance;
import com.engineering.psych.domain.dto.SensitivityAnalysisResult;
import com.engineering.psych.domain.entity.StatisticalModelEntity;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatisticalAnalysisService {

    private final StatisticalModelRepository modelRepository;

    public ModelComparisonResult compareStatisticalModels(List<String> modelIds) {
        List<StatisticalModelEntity> models = modelRepository.findAllById(
                modelIds.stream().map(Long::parseLong).collect(Collectors.toList()));

        return ModelComparisonResult.builder()
                .modelComparisons(compareModelPerformance(models))
                .bestModel(identifyBestModel(models))
                .recommendations(generateModelRecommendations(models))
                .build();
    }

    private Map<String, ModelPerformance> compareModelPerformance(List<StatisticalModelEntity> models) {
        Map<String, ModelPerformance> comparisons = new HashMap<>();

        for (StatisticalModelEntity model : models) {
            ModelPerformance performance = ModelPerformance.builder()
                    .aic(model.getAic())
                    .bic(model.getBic())
                    .rSquared(model.getGoodnessOfFit().get("r_squared"))
                    .adjustedRSquared(model.getGoodnessOfFit().get("adjusted_r_squared"))
                    .predictiveAccuracy(calculatePredictiveAccuracy(model))
                    .build();

            comparisons.put(model.getName(), performance);
        }

        return comparisons;
    }

    private Double calculatePredictiveAccuracy(StatisticalModelEntity model) {
        return 0.0;
    }

    private String identifyBestModel(List<StatisticalModelEntity> models) {
        return models.stream()
                .min(Comparator.comparing(StatisticalModelEntity::getAic))
                .map(StatisticalModelEntity::getName)
                .orElse("No best model identified");
    }

    private Map<String, String> generateModelRecommendations(List<StatisticalModelEntity> models) {
        Map<String, String> recommendations = new HashMap<>();

        for (StatisticalModelEntity model : models) {
            if (model.getAic() < 100) {
                recommendations.put(model.getName(), "Excellent model fit - highly recommended");
            } else if (model.getAic() < 200) {
                recommendations.put(model.getName(), "Good model fit - recommended with caution");
            } else {
                recommendations.put(model.getName(), "Poor model fit - not recommended");
            }
        }

        return recommendations;
    }

    public SensitivityAnalysisResult performSensitivityAnalysis(String modelId, Map<String, Double> parameterVariations) {
        StatisticalModelEntity model = modelRepository.findById(Long.parseLong(modelId))
                .orElseThrow(() -> new RuntimeException("Model not found"));

        return SensitivityAnalysisResult.builder()
                .build();
    }
}
