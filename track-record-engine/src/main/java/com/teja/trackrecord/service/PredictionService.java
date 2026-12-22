package com.teja.trackrecord.service;

import com.teja.trackrecord.dto.PredictionRequest;
import com.teja.trackrecord.dto.PredictionResponse;
import com.teja.trackrecord.entity.Contributor;
import com.teja.trackrecord.entity.Prediction;
import com.teja.trackrecord.entity.Thesis;
import com.teja.trackrecord.repository.ContributorRepository;
import com.teja.trackrecord.repository.PredictionRepository;
import com.teja.trackrecord.repository.ThesisRepository;
import org.springframework.stereotype.Service;
import com.teja.trackrecord.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class PredictionService {

    private final PredictionRepository predictionRepository;
    private final ThesisRepository thesisRepository;
    private final ContributorRepository contributorRepository;

    public PredictionService(
            PredictionRepository predictionRepository,
            ThesisRepository thesisRepository,
            ContributorRepository contributorRepository) {

        this.predictionRepository = predictionRepository;
        this.thesisRepository = thesisRepository;
        this.contributorRepository = contributorRepository;
    }

    public PredictionResponse createPrediction(PredictionRequest request) {

        Thesis thesis = thesisRepository.findById(request.getThesisId())
                .orElseThrow(() -> new ResourceNotFoundException("Thesis not found"));

        Contributor contributor = contributorRepository.findById(request.getContributorId())
                .orElseThrow(() -> new ResourceNotFoundException("Contributor not found"));

        Prediction prediction = new Prediction();

        prediction.setThesis(thesis);
        prediction.setContributor(contributor);
        prediction.setPredictionText(request.getPredictionText());
        prediction.setDirection(request.getDirection());
        prediction.setTargetValue(request.getTargetValue());
        prediction.setConfidence(request.getConfidence());
        prediction.setTargetDate(request.getTargetDate());

        Prediction savedPrediction = predictionRepository.save(prediction);

        return toResponse(savedPrediction);
    }

    public List<PredictionResponse> getAllPredictions() {

        return predictionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PredictionResponse toResponse(Prediction prediction) {

        return new PredictionResponse(
                prediction.getId(),
                prediction.getThesis().getId(),
                prediction.getContributor().getId(),
                prediction.getPredictionText(),
                prediction.getDirection(),
                prediction.getTargetValue(),
                prediction.getConfidence(),
                prediction.getTargetDate(),
                prediction.getStatus(),
                prediction.getCreatedAt()
        );
    }
}