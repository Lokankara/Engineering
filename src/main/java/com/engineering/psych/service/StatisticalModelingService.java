package com.engineering.psych.service;

import com.engineering.psych.dao.DatasetRepository;
import com.engineering.psych.dao.StatisticalModelRepository;
import com.engineering.psych.domain.dto.StatisticalModelingRequest;
import com.engineering.psych.domain.dto.StatisticalModelingResult;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StatisticalModelingService {

    private final StatisticalModelRepository modelRepository;
    private final DatasetRepository datasetRepository;

    public StatisticalModelingResult createStatisticalModel(StatisticalModelingRequest request) {
        return StatisticalModelingResult.builder().build();
    }
}
