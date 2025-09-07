package com.engineering.psych.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "training_curves")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainingCurve {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "operator_id")
    private String operatorId;
    private String skill;
    private Double initialPerformance;
    private Double currentPerformance;
    private Double learningRate;
    private Instant lastUpdated;
}
