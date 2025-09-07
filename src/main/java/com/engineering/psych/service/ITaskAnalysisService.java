package com.engineering.psych.service;


import com.engineering.psych.domain.dto.TaskAnalysisRequest;
import com.engineering.psych.domain.dto.TaskAnalysisResponse;

public interface ITaskAnalysisService {
    TaskAnalysisResponse analyzeTask(TaskAnalysisRequest request);
}
