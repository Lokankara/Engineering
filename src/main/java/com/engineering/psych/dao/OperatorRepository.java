package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.Operator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperatorRepository extends JpaRepository<Operator, Long> {

    @Query("SELECT o FROM Operator o WHERE o.experience >= :minExperience")
    List<Operator> findByMinExperience(@Param("minExperience") Integer minExperience);

    @Query("SELECT o FROM Operator o WHERE o.position = :position")
    List<Operator> findByPosition(@Param("position") String position);

    @Query("SELECT o FROM Operator o ORDER BY o.experience DESC")
    List<Operator> findAllOrderByExperience();
}
