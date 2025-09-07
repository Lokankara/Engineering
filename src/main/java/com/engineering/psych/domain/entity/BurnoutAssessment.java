package com.engineering.psych.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "burnout_assessments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BurnoutAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double burnoutRiskScore;
    private Double stressLevel;
    private Double fatigueLevel;
    private String recommendedMitigation;
    private Instant assessmentDate;
    private Instant assessedAt;
    private String level;
    @ManyToOne
    private Operator operator;
}
