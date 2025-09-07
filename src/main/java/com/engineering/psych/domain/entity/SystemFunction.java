package com.engineering.psych.domain.entity;

import com.engineering.psych.domain.type.FunctionType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "system_functions")
public class SystemFunction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private SystemTask systemTask;

    @Enumerated(EnumType.STRING)
    private FunctionType type;

    private Double humanCapabilityScore;
    private Double machineCapabilityScore;
    private Double performanceWeight;
    private Double informationExchangeWeight;
    private Double responsibilityWeight;
    private Double satisfactionWeight;
}
