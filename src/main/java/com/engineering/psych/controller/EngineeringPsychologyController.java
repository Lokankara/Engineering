package com.engineering.psych.controller;

import com.engineering.psych.domain.dto.AllocationDecision;
import com.engineering.psych.domain.dto.AllocationRequest;
import com.engineering.psych.domain.dto.BurnoutAssessmentRequest;
import com.engineering.psych.domain.dto.BurnoutAssessmentResponse;
import com.engineering.psych.domain.dto.HumanCapability;
import com.engineering.psych.domain.dto.MachineCapability;
import com.engineering.psych.domain.dto.SystemAssessment;
import com.engineering.psych.domain.dto.SystemDesign;
import com.engineering.psych.domain.dto.SystemEvaluationRequest;
import com.engineering.psych.domain.dto.TaskAnalysisRequest;
import com.engineering.psych.domain.dto.TaskAnalysisResponse;
import com.engineering.psych.domain.dto.WorkstationPlan;
import com.engineering.psych.domain.dto.function.FunctionDescriptorRequest;
import com.engineering.psych.domain.dto.function.FunctionDistributionRequest;
import com.engineering.psych.domain.dto.function.FunctionDistributionResult;
import com.engineering.psych.domain.dto.simulation.SimulationRequest;
import com.engineering.psych.domain.dto.simulation.SimulationResult;
import com.engineering.psych.service.EngineeringPsychologyService;
import com.engineering.psych.service.IBurnoutProtectionService;
import com.engineering.psych.service.IFunctionDistributionService;
import com.engineering.psych.service.IOperatorActivityDesignService;
import com.engineering.psych.service.ITaskAnalysisService;
import com.engineering.psych.service.ReliabilityAssessmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import lombok.RequiredArgsConstructor;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequiredArgsConstructor
@RequestMapping("/api/psychology")
@Tag(name = "Engineering Psychology", description = "Endpoints for human-machine system design and assessment")
public class EngineeringPsychologyController {

    private final ITaskAnalysisService ITaskAnalysisService;
    private final IBurnoutProtectionService IBurnoutProtectionService;
    private final IFunctionDistributionService functionDistributionService;
    private final IOperatorActivityDesignService IOperatorActivityDesignService;
    private final ReliabilityAssessmentService reliabilityAssessmentService;
    private final EngineeringPsychologyService engineeringService;


    @PostMapping("/burnout-assessment")
    public ResponseEntity<BurnoutAssessmentResponse> evaluateBurnoutRisk(
            @RequestBody BurnoutAssessmentRequest request) {
        return ResponseEntity.ok(engineeringService.evaluateBurnout(request));
    }

    @PostMapping("/system-evaluation")
    public ResponseEntity<SystemAssessment> evaluateSystemDesign(
            @RequestBody SystemEvaluationRequest request) {
        SystemAssessment assessment = engineeringService.evaluateSystem(
                request.getSystemDesign(), request.getSimulationResult());
        return ResponseEntity.ok(assessment);
    }

    @PostMapping("/comprehensive-evaluation")
    public ResponseEntity<SystemAssessment> performComprehensiveEvaluation(
            @RequestBody SystemDesign design) {
        return ResponseEntity.ok(engineeringService.performComprehensiveEvaluation(design));
    }

    @GetMapping("/features")
    public ResponseEntity<List<String>> getAvailableFeatures() {
        return ResponseEntity.ok(engineeringService.listAvailableFeatures());
    }

    @PostMapping("/simulation")
    public ResponseEntity<SimulationResult> runSimulation(
            @RequestBody SimulationRequest request) {
        return ResponseEntity.ok(engineeringService.runSimulation(request));
    }

    @PostMapping("/function-distribution")
    public ResponseEntity<FunctionDistributionResult> distributeFunctions(
            @RequestBody FunctionDistributionRequest request) {
        return ResponseEntity.ok(engineeringService.distributeFunctions(request));
    }

    @Operation(summary = "Run simulation", description = "Simulate operator and system performance.",
            requestBody = @RequestBody(required = true, description = "Simulation scenario",
                    content = @Content(schema = @Schema(implementation = SimulationRequest.class),
                            examples = @ExampleObject(
                                    value = "{ 'scenarioId': 'scn-2', 'function': { 'functionId': 'f2', 'name': 'Target tracking', 'requiredCognitiveLoad': 0.6, 'requiredMotorPrecision': 0.7, 'requiredPerceptionQuality': 0.8, 'requiredDecisionAccuracy': 0.85, 'informationVolumePerSecond': 40.0, 'safetyCritical': false, 'responsibility': 'FLEXIBLE', 'inputModalities': ['visual'], 'outputModalities': ['verbal'] }, 'human': { 'operatorId': 'op2', 'attention': 0.8, 'workingMemoryCapacity': 0.75, 'decisionAccuracy': 0.82, 'motorPrecision': 0.7, 'perceptionQuality': 0.85, 'fatigueResistance': 0.9, 'satisfactionIndex': 0.8, 'maxCognitiveLoad': 0.85 }, 'machine': { 'systemId': 'sys2', 'processingThroughput': 90, 'sensorQuality': 0.9, 'actuatorPrecision': 0.85, 'decisionAccuracy': 0.88, 'availability': 0.96, 'responseLatency': 0.2, 'maxThroughput': 120 }, 'runs': 100, 'noiseLevel': 0.05 }"))),
            responses = {@ApiResponse(responseCode = "200", description = "Simulation result",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = SimulationResult.class)))})
    @PostMapping("/simulation-interaction")
    public ResponseEntity<SimulationResult> runSimulationInteraction(
            @RequestBody SimulationRequest design) {
        return ResponseEntity.ok(engineeringService.runSimulation(design));
    }

    @Operation(summary = "List available features",
            description = "Supported engineering psychology analysis capabilities for UI integration",
            responses = @ApiResponse(responseCode = "200", description = "List of features"))
    @GetMapping("/features")
    public ResponseEntity<List<String>> listFeatures() {
        return ResponseEntity.ok(engineeringService.listAvailableFeatures());
    }

    /**
     * Allocate functions between humans and machines.
     *
     * @param request allocation request with function descriptors and capabilities
     * @return allocation decisions
     */
    @PostMapping("/allocate")
    @Operation(summary = "Allocate functions", description = "Distribute functions between humans and machines.",
            requestBody = @RequestBody(required = true, description = "Allocation request",
                    content = @Content(schema = @Schema(implementation = AllocationRequest.class),
                            examples = @ExampleObject(
                                    value = "{\n 'scenarioId': 'scn-1',\n 'functions': [{ 'functionId': 'f1', 'name': 'Radar monitoring', 'requiredCognitiveLoad': 0.7, 'requiredMotorPrecision': 0.4, 'requiredPerceptionQuality': 0.8, 'requiredDecisionAccuracy': 0.9, 'informationVolumePerSecond': 50.0, 'safetyCritical': true, 'responsibility': 'FLEXIBLE', 'inputModalities': ['visual'], 'outputModalities': ['manual'] }],\n 'humans': [{ 'operatorId': 'op1', 'attention': 0.9, 'workingMemoryCapacity': 0.8, 'decisionAccuracy': 0.85, 'motorPrecision': 0.7, 'perceptionQuality': 0.9, 'fatigueResistance': 0.8, 'satisfactionIndex': 0.7, 'maxCognitiveLoad': 0.9 }],\n 'machines': [{ 'systemId': 'sys1', 'processingThroughput': 100, 'sensorQuality': 0.95, 'actuatorPrecision': 0.8, 'decisionAccuracy': 0.9, 'availability': 0.95, 'responseLatency': 0.1, 'maxThroughput': 150 }],\n 'informationLatencyConstraint': 0.2,\n 'redundancyPreference': 0.7 }"))),
            responses = {@ApiResponse(responseCode = "200", description = "Allocation decisions returned",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = AllocationDecision.class)))})
    public ResponseEntity<List<AllocationDecision>> allocate(@RequestBody AllocationRequest request) {
        return ResponseEntity.ok(functionDistributionService.allocate(request));
    }

    /**
     * Design operator workstation.
     *
     * @param human     operator capabilities
     * @param functions functions assigned
     * @return workstation plan
     */
    @PostMapping("/design-workstation")
    @Operation(summary = "Design workstation", description = "Generate workstation design for operator.",
            responses = {@ApiResponse(responseCode = "200", description = "Workstation plan",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = WorkstationPlan.class)))})
    public ResponseEntity<WorkstationPlan> designWorkstation(@RequestParam String workstationId,
            @RequestBody HumanCapability human,
            @RequestBody List<FunctionDescriptorRequest> functions) {
        return ResponseEntity.ok(IOperatorActivityDesignService.designWorkstation(workstationId, human, functions));
    }

    /**
     * Assess combined reliability.
     *
     * @param function  function descriptor
     * @param human     operator capability
     * @param machine   system capability
     * @param hFallback human fallback probability
     * @param mFallback machine fallback probability
     * @return reliability score
     */
    @PostMapping("/reliability")
    @Operation(summary = "Assess reliability", description = "Evaluate combined reliability of human and machine.",
            responses = {@ApiResponse(responseCode = "200", description = "Reliability score",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Double.class)))})
    public ResponseEntity<Double> assessReliability(@RequestBody FunctionDescriptorRequest function,
            @RequestBody HumanCapability human,
            @RequestBody MachineCapability machine,
            @RequestParam double hFallback,
            @RequestParam double mFallback) {
        return ResponseEntity.ok(
                reliabilityAssessmentService.assessCombinedReliability(function, human, machine, hFallback, mFallback));
    }

    @PostMapping("/analyze-task")
    public TaskAnalysisResponse analyzeTask(@RequestBody TaskAnalysisRequest request) {
        return ITaskAnalysisService.analyzeTask(request);
    }

    @PostMapping("/assess-burnout")
    public BurnoutAssessmentResponse assessBurnout(@RequestBody BurnoutAssessmentRequest request) {
        return IBurnoutProtectionService.assessAndRecommend(request);
    }
}
