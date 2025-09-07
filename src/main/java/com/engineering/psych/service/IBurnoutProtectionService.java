package com.engineering.psych.service;

import com.engineering.psych.domain.dto.BurnoutAssessmentRequest;
import com.engineering.psych.domain.dto.BurnoutAssessmentResponse;

public interface IBurnoutProtectionService {
    BurnoutAssessmentResponse assessAndRecommend(BurnoutAssessmentRequest request);
}
