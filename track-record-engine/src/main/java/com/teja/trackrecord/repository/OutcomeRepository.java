package com.teja.trackrecord.repository;

import com.teja.trackrecord.entity.Outcome;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OutcomeRepository extends JpaRepository<Outcome, Long> {

    boolean existsByPredictionId(Long predictionId);
}