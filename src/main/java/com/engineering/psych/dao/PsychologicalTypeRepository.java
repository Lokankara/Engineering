package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.PsychologicalTypeEntity;
import com.engineering.psych.domain.type.TypeCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PsychologicalTypeRepository extends JpaRepository<PsychologicalTypeEntity, Long> {
    List<PsychologicalTypeEntity> findByCategory(TypeCategory category);
    PsychologicalTypeEntity findByName(String name);
    List<PsychologicalTypeEntity> findByNameContaining(String nameFragment);
}
