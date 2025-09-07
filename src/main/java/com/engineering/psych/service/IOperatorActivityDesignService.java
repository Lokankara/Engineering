package com.engineering.psych.service;

import com.engineering.psych.domain.dto.function.FunctionDescriptorRequest;
import com.engineering.psych.domain.dto.HumanCapability;
import com.engineering.psych.domain.dto.WorkstationPlan;

import java.util.List;

public interface IOperatorActivityDesignService {
    WorkstationPlan designWorkstation(String workstationId, HumanCapability human,
            List<FunctionDescriptorRequest> functions);
}
