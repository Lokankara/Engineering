package com.engineering.psych.service;

public enum RiskLevel {
    LOW(0.3),
    MEDIUM(0.5),
    HIGH(0.7),
    CRITICAL(0.9);

    private final double riskFactor;

    RiskLevel(double riskFactor) {
        this.riskFactor = riskFactor;
    }

    public double getRiskFactor() {
        return riskFactor;
    }
}
