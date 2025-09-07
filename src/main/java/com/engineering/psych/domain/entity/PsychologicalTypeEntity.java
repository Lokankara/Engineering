package com.engineering.psych.domain.entity;

import com.engineering.psych.domain.type.TypeCategory;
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
@Table(name = "psychological_types")
public class PsychologicalTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private TypeCategory category;

    @ElementCollection
    @CollectionTable(name = "type_characteristics")
    @MapKeyColumn(name = "trait_name")
    @Column(name = "trait_value")
    private Map<String, Double> characteristics;

    @ElementCollection
    @CollectionTable(name = "type_distribution")
    @MapKeyColumn(name = "population_segment")
    @Column(name = "distribution_value")
    private Map<String, Double> populationDistribution;
}
