package com.engineering.psych.domain.type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ComplexityLevel {
    LOW(0.2),
    MEDIUM(0.4),
    HIGH(0.6),
    VERY_HIGH(0.8);

    private final double riskFactor;
}
