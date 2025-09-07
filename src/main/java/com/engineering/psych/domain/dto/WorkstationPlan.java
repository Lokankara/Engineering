package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.WorkstationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkstationPlan {
    private String workstationId;
    private WorkstationType workstationType;
    private List<String> assignedFunctions;
    private List<String> requiredEquipment;
    private Map<String, String> environmentalConditions;
}
