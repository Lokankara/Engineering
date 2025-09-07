package com.engineering.psych.domain.entity;

import com.engineering.psych.domain.type.DataDistribution;
import com.engineering.psych.domain.type.TraitCategory;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "personality_traits")
public class PersonalityTraitEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private TraitCategory category;

    private Double minValue;
    private Double maxValue;
    private Double meanValue;
    private Double standardDeviation;

    @Enumerated(EnumType.STRING)
    private DataDistribution distributionType;

    @ElementCollection
    @CollectionTable(name = "trait_correlations")
    @MapKeyColumn(name = "correlated_trait")
    @Column(name = "correlation_value")
    private Map<String, Double> correlations;
}
