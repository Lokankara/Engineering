package com.engineering.psych.domain.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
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
@Table(name = "personality_profiles")
public class PersonalityProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subjectId;

    @ElementCollection
    @CollectionTable(name = "profile_traits")
    @MapKeyColumn(name = "trait_name")
    @Column(name = "trait_value")
    private Map<String, Double> traitValues;

    @ElementCollection
    @CollectionTable(name = "profile_types")
    @MapKeyColumn(name = "type_name")
    @Column(name = "type_match_score")
    private Map<String, Double> typeMatches;

    private String dominantType;
    private Double profileConsistency;
    private Double selfAwarenessLevel;
}
