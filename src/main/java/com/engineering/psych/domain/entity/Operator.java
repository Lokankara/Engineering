package com.engineering.psych.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "operators")
public class Operator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String position;
    private Integer experience;

    @ElementCollection
    @CollectionTable(name = "operator_skills")
    @MapKeyColumn(name = "skill_name")
    @Column(name = "skill_level")
    private Map<String, Integer> skills;

    @ElementCollection
    @CollectionTable(name = "operator_characteristics")
    @MapKeyColumn(name = "characteristic_name")
    @Column(name = "characteristic_value")
    private Map<String, Double> psychologicalCharacteristics;
    @OneToOne(mappedBy = "operator", cascade = CascadeType.ALL)
    private OperatorProfile profile;
    @OneToMany(mappedBy = "operator", cascade = CascadeType.ALL)
    private List<OperatorFunctionAssignment> assignments;
}
