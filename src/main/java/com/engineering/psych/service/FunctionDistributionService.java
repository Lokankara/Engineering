package com.engineering.psych.service;

import com.engineering.psych.dao.FunctionRepository;
import com.engineering.psych.domain.dto.SystemRequirements;
import com.engineering.psych.domain.dto.function.FunctionAssignment;
import com.engineering.psych.domain.dto.function.FunctionDistributionRequest;
import com.engineering.psych.domain.dto.function.FunctionDistributionResult;
import com.engineering.psych.domain.entity.SystemFunction;
import com.engineering.psych.domain.type.FunctionType;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FunctionDistributionService {

    private final FunctionRepository functionRepository;

    public FunctionDistributionResult distributeFunctions(FunctionDistributionRequest request) {
        List<SystemFunction> allFunctions = functionRepository.findByTaskId(request.getScenarioId());
        FunctionDistributionResult result = FunctionDistributionResult.builder()
                .assignments(new ArrayList<>())
                .humanFunctionsCount(0)
                .machineFunctionsCount(0)
                .hybridFunctionsCount(0)
                .totalEffectiveness(0.0)
                .build();

        for (SystemFunction function : allFunctions) {
            FunctionAssignment assignment = evaluateFunctionAssignment(function);
            result.getAssignments().add(assignment);

            switch (assignment.getFunctionType()) {
                case HUMAN -> result.setHumanFunctionsCount(result.getHumanFunctionsCount() + 1);
                case MACHINE -> result.setMachineFunctionsCount(result.getMachineFunctionsCount() + 1);
                case HYBRID -> result.setHybridFunctionsCount(result.getHybridFunctionsCount() + 1);
            }

            result.setTotalEffectiveness(result.getTotalEffectiveness() +
                    Math.max(assignment.getHumanEffectiveness(), assignment.getMachineEffectiveness()));
        }

        result.setTotalEffectiveness(result.getTotalEffectiveness() / allFunctions.size());
        return result;
    }

    private FunctionAssignment evaluateFunctionAssignment(SystemFunction function) {
        FunctionAssignment assignment = new FunctionAssignment();
        assignment.setFunctionId(function.getId());

        double humanAdvantage = calculateHumanAdvantage(function);
        double machineAdvantage = calculateMachineAdvantage(function);

        if (humanAdvantage > machineAdvantage * 1.5) {
            assignment.setFunctionType(FunctionType.HUMAN);
        } else if (machineAdvantage > humanAdvantage * 1.5) {
            assignment.setFunctionType(FunctionType.MACHINE);
        } else {
            assignment.setFunctionType(FunctionType.HYBRID);
            assignment.setCollaborationLevel((humanAdvantage + machineAdvantage) / 2);
        }

        assignment.setHumanEffectiveness(humanAdvantage);
        assignment.setMachineEffectiveness(machineAdvantage);

        return assignment;
    }

    public FunctionDistributionResult distributeFunctions(SystemRequirements requirements) {
        FunctionDistributionResult result = new FunctionDistributionResult();
        List<SystemFunction> allFunctions = functionRepository.findAll();

        for (SystemFunction function : allFunctions) {
            FunctionAssignment assignment = evaluateFunctionAssignment(function);

            applyPreferentialCapabilitiesPrinciple(assignment);
            applyPerformanceMaximizationPrinciple(assignment);
            applyInformationExchangePrinciple(assignment);
            applyComplementarityPrinciple(assignment);
            applyResponsibilityPrinciple(assignment);
            applySatisfactionPrinciple(assignment);

            result.addAssignment(assignment);
        }

        return result;
    }

    private double calculateHumanAdvantage(SystemFunction function) {
        double advantage = 0;
        advantage += function.getHumanCapabilityScore() * 0.3;
        advantage += function.getResponsibilityWeight() * 0.25;
        advantage += function.getSatisfactionWeight() * 0.2;
        return Math.min(advantage, 1.0);
    }

    private double calculateMachineAdvantage(SystemFunction function) {
        double advantage = 0;
        advantage += function.getMachineCapabilityScore() * 0.4;
        advantage += function.getPerformanceWeight() * 0.3;
        advantage += function.getInformationExchangeWeight() * 0.3;
        return Math.min(advantage, 1.0);
    }

    private void applyPreferentialCapabilitiesPrinciple(FunctionAssignment assignment) {
        if (assignment.getHumanEffectiveness() > assignment.getMachineEffectiveness()) {
            assignment.setFunctionType(FunctionType.HUMAN);
        }
    }

    private void applyPerformanceMaximizationPrinciple(FunctionAssignment assignment) {
        if (assignment.getMachineEffectiveness() > 0.8 && assignment.getFunctionType() == FunctionType.HUMAN) {
            assignment.setFunctionType(FunctionType.HYBRID);
            assignment.setCollaborationLevel(0.7);
        }
    }

    private void applyInformationExchangePrinciple(FunctionAssignment assignment) {
        if (assignment.getFunctionType() == FunctionType.HYBRID && assignment.getCollaborationLevel() < 0.5) {
            assignment.setFunctionType(FunctionType.MACHINE);
        }
    }

    private void applyComplementarityPrinciple(FunctionAssignment assignment) {
        if (assignment.getFunctionType() == FunctionType.HYBRID) {
            assignment.setCollaborationLevel(
                    Math.max(assignment.getCollaborationLevel(), 0.6)
            );
        }
    }

    private void applyResponsibilityPrinciple(FunctionAssignment assignment) {
        if (assignment.getHumanEffectiveness() > 0.7 && assignment.getWeight() > 0.8) {
            assignment.setFunctionType(FunctionType.HUMAN);
        }
    }

    private void applySatisfactionPrinciple(FunctionAssignment assignment) {
        if (assignment.getWeight() > 0.7 && assignment.getHumanEffectiveness() > 0.6) {
            assignment.setFunctionType(FunctionType.HUMAN);
        }
    }
}
