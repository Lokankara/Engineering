package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.BurnoutAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BurnoutAssessmentRepository extends JpaRepository<BurnoutAssessment, Long> {
}
