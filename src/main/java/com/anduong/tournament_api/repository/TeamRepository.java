package com.anduong.tournament_api.repository;

import com.anduong.tournament_api.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team,Long> {
}