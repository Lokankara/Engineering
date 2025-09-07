package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.PersonalityTraitEntity;
import com.engineering.psych.domain.type.TraitCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PersonalityTraitRepository extends JpaRepository<PersonalityTraitEntity, Long> {
    PersonalityTraitEntity findByName(String name);
    List<PersonalityTraitEntity> findByCategory(TraitCategory category);
    List<PersonalityTraitEntity> findByDistributionType(String distributionType);
}
