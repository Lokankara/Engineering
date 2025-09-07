package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.OperatorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OperatorProfileRepository extends JpaRepository<OperatorProfile, Long> {
}
