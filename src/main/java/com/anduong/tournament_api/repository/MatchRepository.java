package com.anduong.tournament_api.repository;

import com.anduong.tournament_api.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByTournamentIdOrderByRoundNumberAscMatchOrderAsc(Long tournamentId);
}