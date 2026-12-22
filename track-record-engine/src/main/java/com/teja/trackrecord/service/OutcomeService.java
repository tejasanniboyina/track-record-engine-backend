package com.teja.trackrecord.service;

import com.teja.trackrecord.dto.OutcomeRequest;
import com.teja.trackrecord.dto.OutcomeResponse;
import com.teja.trackrecord.entity.*;
import com.teja.trackrecord.exception.ResourceNotFoundException;
import com.teja.trackrecord.repository.OutcomeRepository;
import com.teja.trackrecord.repository.PredictionRepository;
import org.springframework.stereotype.Service;
import com.teja.trackrecord.exception.BadRequestException;

@Service
public class OutcomeService {

    private final OutcomeRepository outcomeRepository;
    private final PredictionRepository predictionRepository;

    public OutcomeService(
            OutcomeRepository outcomeRepository,
            PredictionRepository predictionRepository) {

        this.outcomeRepository = outcomeRepository;
        this.predictionRepository = predictionRepository;
    }

    public OutcomeResponse evaluatePrediction(OutcomeRequest request) {

        Prediction prediction = predictionRepository.findById(request.getPredictionId())
                .orElseThrow(() -> new ResourceNotFoundException("Prediction not found"));

        if (outcomeRepository.existsByPredictionId(request.getPredictionId())) {
            throw new BadRequestException(
                    "Prediction has already been evaluated"
            );
        }

        OutcomeResult result = calculateResult(
                prediction,
                request.getActualValue()
        );

        Outcome outcome = new Outcome();
        outcome.setPrediction(prediction);
        outcome.setActualValue(request.getActualValue());
        outcome.setResult(result);

        prediction.setStatus(
                result == OutcomeResult.CORRECT
                        ? PredictionStatus.CORRECT
                        : PredictionStatus.INCORRECT
        );

        predictionRepository.save(prediction);

        Outcome savedOutcome = outcomeRepository.save(outcome);

        return new OutcomeResponse(
                savedOutcome.getId(),
                prediction.getId(),
                savedOutcome.getActualValue(),
                savedOutcome.getResult(),
                savedOutcome.getEvaluatedAt()
        );
    }

    private OutcomeResult calculateResult(
            Prediction prediction,
            Double actualValue) {

        return switch (prediction.getDirection()) {

            case UP ->
                    actualValue >= prediction.getTargetValue()
                            ? OutcomeResult.CORRECT
                            : OutcomeResult.INCORRECT;

            case DOWN ->
                    actualValue <= prediction.getTargetValue()
                            ? OutcomeResult.CORRECT
                            : OutcomeResult.INCORRECT;

            case FLAT ->
                    Math.abs(actualValue - prediction.getTargetValue()) <= 5
                            ? OutcomeResult.CORRECT
                            : OutcomeResult.INCORRECT;
        };
    }
}