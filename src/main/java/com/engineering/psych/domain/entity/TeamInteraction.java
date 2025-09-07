package com.engineering.psych.domain.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Entity
@Table(name = "team_interactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamInteraction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String teamId;
    @Column(name = "operator_id")
    private String operatorId;
    @ElementCollection
    @CollectionTable(name = "interaction_metrics", joinColumns = @JoinColumn(name = "interaction_id"))
    @MapKeyColumn(name = "metric")
    @Column(name = "value")
    private Map<String, Double> metrics;
    private Instant recordedAt;
}
