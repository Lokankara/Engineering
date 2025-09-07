package com.engineering.psych.domain.dto.simulation;

import com.engineering.psych.domain.dto.ErrorRecord;
import com.engineering.psych.domain.dto.MachinePerformance;
import com.engineering.psych.domain.dto.OperatorPerformance;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SimulationIteration {
    private List<OperatorPerformance> operatorPerformances;
    private List<MachinePerformance> machinePerformances;
    private List<ErrorRecord> errors;

    public void addOperatorPerformance(OperatorPerformance performance) {
        operatorPerformances.add(performance);
    }

    public void addMachinePerformance(MachinePerformance performance) {
        machinePerformances.add(performance);
    }

    public void addError(ErrorRecord error) {
        errors.add(error);
    }
}
