package com.engineering.psych.dao;

import com.engineering.psych.domain.type.DataDistribution;
import com.engineering.psych.domain.entity.DatasetEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DatasetRepository extends JpaRepository<DatasetEntity, Long> {
    List<DatasetEntity> findByDataDistribution(DataDistribution distribution);
    List<DatasetEntity> findBySampleSizeGreaterThan(Integer minSampleSize);
    List<DatasetEntity> findByNumberOfVariablesBetween(Integer minVars, Integer maxVars);
}
