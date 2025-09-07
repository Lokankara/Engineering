package com.engineering.psych.domain.entity;

import com.engineering.psych.domain.type.TaskType;
import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "system_tasks")
public class SystemTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private TaskType type;

    @ElementCollection
    @CollectionTable(name = "task_characteristics")
    @MapKeyColumn(name = "characteristic_name")
    @Column(name = "characteristic_value")
    private Map<String, Double> characteristics;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "systemTask")
    private List<SystemFunction> systemFunctions;
}
