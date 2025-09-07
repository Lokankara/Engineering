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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Entity
@Table(name = "operator_profiles")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OperatorProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String role;
    private String qualificationLevel;
    private String position;
    @OneToOne
    @JoinColumn(name = "operator_id")
    private Operator operator;
    @ElementCollection
    @CollectionTable(name = "operator_traits", joinColumns = @JoinColumn(name = "profile_id"))
    @MapKeyColumn(name = "trait_key")
    @Column(name = "trait_value")
    private Map<String, String> traits;
    private Instant createdAt;
}
