package com.engineering.psych.domain.entity;

import com.engineering.psych.domain.type.ModelType;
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
@Table(name = "statistical_models")
public class StatisticalModelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private ModelType modelType;

    @ElementCollection
    @CollectionTable(name = "model_parameters")
    @MapKeyColumn(name = "parameter_name")
    @Column(name = "parameter_value")
    private Map<String, Double> parameters;

    @ElementCollection
    @CollectionTable(name = "model_goodness_of_fit")
    @MapKeyColumn(name = "fit_metric")
    @Column(name = "fit_value")
    private Map<String, Double> goodnessOfFit;

    private Double aic;
    private Double bic;
    private Double logLikelihood;
}
