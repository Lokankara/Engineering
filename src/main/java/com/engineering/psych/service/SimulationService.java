package com.engineering.psych.service;

import com.engineering.psych.domain.dto.ErrorRecord;
import com.engineering.psych.domain.dto.MachinePerformance;
import com.engineering.psych.domain.dto.MachineSystemRequest;
import com.engineering.psych.domain.dto.OperatorPerformance;
import com.engineering.psych.domain.dto.OperatorRequest;
import com.engineering.psych.domain.dto.SystemDesign;
import com.engineering.psych.domain.dto.simulation.SimulationIteration;
import com.engineering.psych.domain.dto.simulation.SimulationRequest;
import com.engineering.psych.domain.dto.simulation.SimulationResult;
import com.engineering.psych.domain.entity.Operator;
import com.engineering.psych.domain.type.AutomationDegree;
import com.engineering.psych.domain.type.CommunicationProtocol;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class SimulationService {

    public SimulationResult runSimulation(SimulationRequest request) {
        SimulationResult result = new SimulationResult();
        result.setScenarioId(request.getScenarioId());
        result.setIterations(new ArrayList<>());

        List<Double> taskTimes = new ArrayList<>();
        List<Double> errorRates = new ArrayList<>();

        for (int i = 0; i < request.getRuns(); i++) {
            SimulationIteration iteration = SimulationIteration.builder()
                    .operatorPerformances(new ArrayList<>())
                    .machinePerformances(new ArrayList<>())
                    .errors(new ArrayList<>())
                    .build();

            double humanScore = request.getHuman() != null
                    ? 0.5 * request.getHuman().getAttention() + 0.5 * request.getHuman().getDecisionAccuracy()
                    : 0.5;
            double machineScore = request.getMachine() != null
                    ? 0.5 * request.getMachine().getProcessingThroughput() /
                    Math.max(request.getMachine().getMaxThroughput(), 1)
                    + 0.5 * request.getMachine().getDecisionAccuracy()
                    : 0.5;

            double taskTime = 1.0 / (humanScore + machineScore + request.getNoiseLevel());
            double errorRate = 1.0 - (humanScore + machineScore) / 2.0;

            taskTimes.add(taskTime);
            errorRates.add(errorRate);

            if (request.getHuman() != null) {
                OperatorPerformance opPerf = OperatorPerformance.builder()
                        .operatorId(request.getHuman().getOperatorId())
                        .informationProcessingTime(taskTime)
                        .decisionMakingQuality(humanScore)
                        .motorActionsEfficiency(humanScore)
                        .communicationEffectiveness(humanScore)
                        .errorRate(errorRate)
                        .overallPerformance((humanScore + 1.0 - errorRate) / 2.0)
                        .build();
                iteration.addOperatorPerformance(opPerf);
            }

            if (request.getMachine() != null) {
                MachinePerformance machPerf = MachinePerformance.builder()
                        .machineId(request.getMachine().getSystemId())
                        .systemName(request.getMachine().getSystemName())
                        .processingSpeed(request.getMachine().getProcessingThroughput())
                        .accuracy(request.getMachine().getDecisionAccuracy())
                        .efficiencyScore((machineScore + 1.0 - errorRate) / 2.0)
                        .availabilityScore(request.getMachine().getAvailability())
                        .uptime(request.getMachine().getAvailability())
                        .reliabilityScore(machineScore)
                        .build();
                iteration.addMachinePerformance(machPerf);
            }
            result.addIteration(iteration);
        }

        double avgTaskTime = taskTimes.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        double avgErrorRate = errorRates.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        double stdDevTaskTime =
                Math.sqrt(taskTimes.stream().mapToDouble(t -> Math.pow(t - avgTaskTime, 2)).average().orElse(0.0));
        double stdDevErrorRate =
                Math.sqrt(errorRates.stream().mapToDouble(e -> Math.pow(e - avgErrorRate, 2)).average().orElse(0.0));

        result.setAverageTaskTime(avgTaskTime);
        result.setAverageErrorRate(avgErrorRate);
        result.setStdDevTaskTime(stdDevTaskTime);
        result.setStdDevErrorRate(stdDevErrorRate);
        result.setAveragePerformance(1.0 - avgErrorRate);
        result.setSystemEffectiveness((1.0 - avgErrorRate) * avgTaskTime);

        return result;
    }

    public SimulationIteration runSimulationIteration(SystemDesign design) {
        SimulationIteration iteration = SimulationIteration.builder()
                .operatorPerformances(new ArrayList<>())
                .machinePerformances(new ArrayList<>())
                .errors(new ArrayList<>())
                .build();

        if (design.getOperators() != null) {
            for (OperatorRequest operatorRequest : design.getOperators()) {
                Operator operator = Operator.builder()
                        .id(null)
                        .name(operatorRequest.getName())
                        .experience(operatorRequest.getExperience())
                        .skills(operatorRequest.getSkills())
                        .psychologicalCharacteristics(operatorRequest.getPsychologicalCharacteristics())
                        .build();

                OperatorPerformance performance = OperatorPerformance.builder()
                        .operatorId(operatorRequest.getId())
                        .informationProcessingTime(simulateInformationProcessing(operator, design))
                        .decisionMakingQuality(simulateDecisionMaking(operator, design))
                        .motorActionsEfficiency(simulateMotorActions(operator, design))
                        .communicationEffectiveness(simulateCommunication(operator, design))
                        .errorRate(simulateErrors(operator, design))
                        .build();

                performance.setOverallPerformance(calculateOverallPerformance(performance));
                iteration.addOperatorPerformance(performance);
            }
        }

        if (design.getMachineSystems() != null) {
            for (MachineSystemRequest machineRequest : design.getMachineSystems()) {
                MachinePerformance performance = MachinePerformance.builder()
                        .machineId(machineRequest.getSystemId())
                        .systemName(machineRequest.getSystemName())
                        .reliabilityScore(machineRequest.getCapabilityScores().getOrDefault("reliability", 0.9))
                        .efficiencyScore(machineRequest.getCapabilityScores().getOrDefault("efficiency", 0.85))
                        .availabilityScore(machineRequest.getCapabilityScores().getOrDefault("availability", 0.95))
                        .build();

                iteration.addMachinePerformance(performance);
            }
        }

        recordErrorsAndFailures(iteration);

        return iteration;
    }

    private double simulateInformationProcessing(Operator operator, SystemDesign design) {
        double baseTime = 1000.0;
        double skillModifier = 1.0 - (operator.getSkills().getOrDefault("information_processing", 5) / 10.0);
        double fatigueFactor = operator.getPsychologicalCharacteristics().getOrDefault("fatigue", 1.0);

        double taskComplexityFactor = design.getFunctions() != null ?
                1.0 + (design.getFunctions().size() / 20.0) : 1.0;

        return baseTime * skillModifier * fatigueFactor * taskComplexityFactor;
    }

    private double simulateDecisionMaking(Operator operator, SystemDesign design) {
        double baseQuality = 0.8;
        double experienceModifier = operator.getExperience() / 100.0;
        double stressFactor = 1.0 - (operator.getPsychologicalCharacteristics().getOrDefault("stress", 0.5) * 0.2);

        double environmentModifier = design.getOperationalEnvironment() != null &&
                "HIGH_NOISE".equalsIgnoreCase(design.getOperationalEnvironment().name()) ? 0.9 : 1.0;

        return Math.min(baseQuality + experienceModifier * stressFactor, 1.0) * environmentModifier;
    }

    private double simulateMotorActions(Operator operator, SystemDesign design) {
        double baseEfficiency = 0.9;
        double skillModifier = operator.getSkills().getOrDefault("motor_skills", 7) / 10.0;
        double fatigueFactor = 1.0 - (operator.getPsychologicalCharacteristics().getOrDefault("fatigue", 1.0) * 0.1);

        double workstationPenalty = design.getWorkstationPlans() != null && !design.getWorkstationPlans().isEmpty()
                ? 1.0 : 0.95;

        return baseEfficiency * skillModifier * fatigueFactor * workstationPenalty;
    }

    private double simulateCommunication(Operator operator, SystemDesign design) {
        double baseEffectiveness = 0.85;
        double communicationSkill = operator.getSkills().getOrDefault("communication", 6) / 10.0;
        double stressFactor = 1.0 - (operator.getPsychologicalCharacteristics().getOrDefault("stress", 0.5) * 0.15);

        double protocolModifier = design.getCommunicationProtocol() != null &&
                design.getCommunicationProtocol().equals(CommunicationProtocol.STANDARD_PROTOCOL) ? 1.1 : 1.0;

        return baseEffectiveness * communicationSkill * stressFactor * protocolModifier;
    }

    private double simulateErrors(Operator operator, SystemDesign design) {
        double baseErrorRate = 0.05;
        double experienceModifier = 1.0 - (operator.getExperience() / 200.0);
        double fatigueFactor = operator.getPsychologicalCharacteristics().getOrDefault("fatigue", 1.0);
        double stressFactor = operator.getPsychologicalCharacteristics().getOrDefault("stress", 0.5);

        double automationEffect = design.getAutomationDegree() != null &&
                design.getAutomationDegree().equals(AutomationDegree.HIGHLY_AUTOMATED) ? 0.8 : 1.0;

        return baseErrorRate * experienceModifier * fatigueFactor * stressFactor * automationEffect;
    }

    private double calculateOverallPerformance(OperatorPerformance performance) {
        double timeScore = 1.0 - (performance.getInformationProcessingTime() / 5000.0);
        double qualityScore = performance.getDecisionMakingQuality();
        double efficiencyScore = performance.getMotorActionsEfficiency();
        double communicationScore = performance.getCommunicationEffectiveness();
        double errorScore = 1.0 - performance.getErrorRate();

        return (timeScore * 0.2 + qualityScore * 0.3 + efficiencyScore * 0.2 +
                communicationScore * 0.15 + errorScore * 0.15);
    }

    private void recordErrorsAndFailures(SimulationIteration iteration) {
        Random random = new Random();
        int errorCount = random.nextInt(5);

        for (int i = 0; i < errorCount; i++) {
            ErrorRecord error = new ErrorRecord();
            error.setTimestamp(new Date());
            error.setSeverity(random.nextDouble() > 0.7 ? "HIGH" : "LOW");
            error.setDescription("Simulated error " + (i + 1));
            iteration.addError(error);
        }
    }
}
