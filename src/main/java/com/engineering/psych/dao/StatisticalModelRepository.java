package com.engineering.psych.dao;

import com.engineering.psych.domain.type.ModelType;
import com.engineering.psych.domain.entity.StatisticalModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StatisticalModelRepository extends JpaRepository<StatisticalModelEntity, Long> {
    List<StatisticalModelEntity> findByModelType(ModelType modelType);
    List<StatisticalModelEntity> findByAicLessThan(Double aicThreshold);
    List<StatisticalModelEntity> findByBicLessThan(Double bicThreshold);
}
