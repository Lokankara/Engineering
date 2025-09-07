package com.engineering.psych.domain.entity;

import com.engineering.psych.domain.type.DataDistribution;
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
@Table(name = "datasets")
public class DatasetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ElementCollection
    @CollectionTable(name = "dataset_variables")
    @MapKeyColumn(name = "variable_name")
    @Column(name = "variable_type")
    private Map<String, String> variables;

    private Integer sampleSize;
    private Integer numberOfVariables;

    @ElementCollection
    @CollectionTable(name = "dataset_descriptive_stats")
    @MapKeyColumn(name = "statistic_name")
    @Column(name = "statistic_value")
    private Map<String, Double> descriptiveStatistics;

    @Enumerated(EnumType.STRING)
    private DataDistribution dataDistribution;
}
