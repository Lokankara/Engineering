package com.engineering.psych.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class ClassificationApproach {
    private Boolean useTraitBased;
    private Boolean useTypeBased;
    private Boolean useCognitiveMapping;
    private Boolean useValueAnalysis;
    private Boolean useDynamicAssessment;
}
