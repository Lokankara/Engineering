package com.engineering.psych.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "task_analyses")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskAnalysis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "task_id")
    private String taskId;
    @Column(name = "operator_id")
    private String operatorId;
    private String description;
    private Double cognitiveLoadScore;
    private Double errorPronenessScore;
    private Instant analyzedAt;
}
