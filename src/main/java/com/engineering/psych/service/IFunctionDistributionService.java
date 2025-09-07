package com.engineering.psych.service;

import com.engineering.psych.domain.dto.AllocationDecision;
import com.engineering.psych.domain.dto.AllocationRequest;

import java.util.List;

public interface IFunctionDistributionService {
    List<AllocationDecision> allocate(AllocationRequest request);
}
