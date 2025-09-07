package com.engineering.psych.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AllocationDecision {
    public enum AllocationType {HUMAN, MACHINE, HYBRID, HUMAN_PRIMARY_WITH_MACHINE_BACKUP, MACHINE_PRIMARY_WITH_HUMAN_BACKUP}
    private String functionId;
    private AllocationType allocation;
    private String primaryActorId;
    private String secondaryActorId;
    private double scoreHuman;
    private double scoreMachine;
    private double combinedScore;
}
