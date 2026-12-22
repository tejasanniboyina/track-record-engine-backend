package com.teja.trackrecord.repository;

import com.teja.trackrecord.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PredictionRepository extends JpaRepository<Prediction, Long> {

    List<Prediction> findByContributorId(Long contributorId);

    List<Prediction> findByThesisId(Long thesisId);
}