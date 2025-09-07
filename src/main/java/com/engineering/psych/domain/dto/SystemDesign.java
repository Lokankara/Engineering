package com.engineering.psych.domain.dto;

import com.engineering.psych.domain.type.AutomationDegree;
import com.engineering.psych.domain.type.CommunicationProtocol;
import com.engineering.psych.domain.type.HumanMachineRatio;
import com.engineering.psych.domain.type.IntegrationLevel;
import com.engineering.psych.domain.type.OperationalEnvironment;
import com.engineering.psych.domain.type.SystemType;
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
public class SystemDesign {
    private String systemName;
    private String systemDescription;
    private SystemType systemType;
    private OperationalEnvironment operationalEnvironment;
    private List<SystemFunctionRequest> functions;
    private List<OperatorRequest> operators;
    private List<MachineSystemRequest> machineSystems;
    private Map<String, Double> performanceRequirements;
    private Map<String, Double> safetyRequirements;
    private Map<String, String> designConstraints;
    private HumanMachineRatio humanMachineRatio;
    private IntegrationLevel integrationLevel;
    private AutomationDegree automationDegree;
    private List<WorkstationPlan> workstationPlans;
    private CommunicationProtocol communicationProtocol;
}
