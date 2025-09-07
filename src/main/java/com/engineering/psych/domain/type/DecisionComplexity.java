package com.engineering.psych.domain.type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum DecisionComplexity {
    SIMPLE,
    MODERATE,
    COMPLEX,
    STRATEGIC
}
