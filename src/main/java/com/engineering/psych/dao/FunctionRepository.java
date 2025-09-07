package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.SystemFunction;
import com.engineering.psych.domain.type.FunctionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FunctionRepository extends JpaRepository<SystemFunction, Long> {

    @Query("SELECT f FROM SystemFunction f WHERE f.systemTask.id = :taskId")
    List<SystemFunction> findByTaskId(@Param("taskId") String taskId);

    @Query("SELECT f FROM SystemFunction f WHERE f.type = :type")
    List<SystemFunction> findByType(@Param("type") FunctionType type);

    @Query("SELECT f FROM SystemFunction f ORDER BY f.humanCapabilityScore DESC")
    List<SystemFunction> findAllOrderByHumanCapability();

    @Query("SELECT f FROM SystemFunction f ORDER BY f.machineCapabilityScore DESC")
    List<SystemFunction> findAllOrderByMachineCapability();
}
