package com.anduong.tournament_api.repository;

import com.anduong.tournament_api.entity.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentRepository extends JpaRepository<Tournament,Long> {
}