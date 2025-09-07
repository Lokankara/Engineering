package com.engineering.psych.controller;

import com.engineering.psych.domain.dto.ActivityAlgorithm;
import com.engineering.psych.domain.dto.DesignRequest;
import com.engineering.psych.domain.dto.OperatorEvaluation;
import com.engineering.psych.service.ActivityDesignService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/activity-design")
@RequiredArgsConstructor
public class ActivityDesignController {

    private final ActivityDesignService designService;

    @PostMapping("/design-algorithm")
    public ResponseEntity<ActivityAlgorithm> designActivityAlgorithm(
            @RequestBody DesignRequest request) {
        return ResponseEntity.ok(designService.designActivityAlgorithm(request));
    }

    @PostMapping("/evaluate-operator")
    public ResponseEntity<OperatorEvaluation> evaluateOperator(
            @RequestBody DesignRequest operator) {
        return ResponseEntity.ok(designService.evaluateOperatorCapabilities(operator));
    }
}
