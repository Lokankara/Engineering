package com.engineering.psych.dao;

import com.engineering.psych.domain.entity.TeamInteraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamInteractionRepository extends JpaRepository<TeamInteraction, Long> {
    List<TeamInteraction> findByTeamId(String teamId);
}
