package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.TrainingCurve;
import org.springframework.data.jpa.repository.JpaRepository;
import jdk.jfr.Registered;

import java.util.List;

@Registered
public interface TrainingCurveRepository extends JpaRepository<TrainingCurve, Long> {
    List<TrainingCurve> findByOperatorId(String operatorId);
}
