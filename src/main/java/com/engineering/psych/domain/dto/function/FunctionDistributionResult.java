package com.engineering.psych.domain.dto.function;

import com.engineering.psych.domain.dto.AllocationDecision;
import com.engineering.psych.domain.type.FunctionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FunctionDistributionResult {
    private String scenarioId;
    private String principleApplied;
    private List<AllocationDecision> allocationDecisions;
    private List<FunctionAssignment> assignments;
    private int humanFunctionsCount;
    private int machineFunctionsCount;
    private int hybridFunctionsCount;
    private double totalEffectiveness;

    public void addAssignment(FunctionAssignment assignment) {
        assignments.add(assignment);
        if (assignment.getFunctionType() == FunctionType.HUMAN) humanFunctionsCount++;
        if (assignment.getFunctionType() == FunctionType.MACHINE) machineFunctionsCount++;
        if (assignment.getFunctionType() == FunctionType.HYBRID) hybridFunctionsCount++;
        totalEffectiveness = (totalEffectiveness * (assignments.size() - 1) +
                Math.max(assignment.getHumanEffectiveness(), assignment.getMachineEffectiveness())) / assignments.size();
    }
}
