package com.teja.trackrecord.service;

import com.teja.trackrecord.dto.*;
import com.teja.trackrecord.entity.Contributor;
import com.teja.trackrecord.entity.Prediction;
import com.teja.trackrecord.entity.PredictionDirection;
import com.teja.trackrecord.entity.PredictionStatus;
import com.teja.trackrecord.exception.ResourceNotFoundException;
import com.teja.trackrecord.repository.ContributorRepository;
import com.teja.trackrecord.repository.PredictionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackRecordService {

    private final ContributorRepository contributorRepository;
    private final PredictionRepository predictionRepository;

    public TrackRecordService(
            ContributorRepository contributorRepository,
            PredictionRepository predictionRepository) {

        this.contributorRepository = contributorRepository;
        this.predictionRepository = predictionRepository;
    }

    public TrackRecordResponse getTrackRecord(Long contributorId) {

        Contributor contributor = contributorRepository.findById(contributorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contributor not found"));

        List<Prediction> predictions =
                predictionRepository.findByContributorId(contributorId);

        int totalPredictions = predictions.size();

        int correctPredictions = (int) predictions.stream()
                .filter(prediction ->
                        prediction.getStatus().name().equals("CORRECT"))
                .count();

        int incorrectPredictions = (int) predictions.stream()
                .filter(prediction ->
                        prediction.getStatus().name().equals("INCORRECT"))
                .count();

        int evaluatedPredictions =
                correctPredictions + incorrectPredictions;

        double accuracy = evaluatedPredictions == 0
                ? 0
                : Math.round(
                (correctPredictions * 10000.0)
                        / evaluatedPredictions
        ) / 100.0;

        double averageConfidence = predictions.stream()
                .mapToDouble(Prediction::getConfidence)
                .average()
                .orElse(0);

        return new TrackRecordResponse(
                contributor.getId(),
                contributor.getName(),
                totalPredictions,
                correctPredictions,
                incorrectPredictions,
                accuracy,
                averageConfidence
        );
    }

    public List<PredictionHistoryResponse> getPredictionHistory(Long contributorId) {

        contributorRepository.findById(contributorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contributor not found"));

        List<Prediction> predictions =
                predictionRepository.findByContributorId(contributorId);

        return predictions.stream()
                .map(prediction -> new PredictionHistoryResponse(
                        prediction.getId(),
                        prediction.getThesis().getId(),
                        prediction.getThesis().getAsset(),
                        prediction.getPredictionText(),
                        prediction.getDirection(),
                        prediction.getTargetValue(),
                        prediction.getConfidence(),
                        prediction.getTargetDate(),
                        prediction.getStatus(),
                        prediction.getCreatedAt()
                ))
                .toList();
    }

    public List<AssetPerformanceResponse> getAssetPerformance(Long contributorId) {

        contributorRepository.findById(contributorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contributor not found"));

        List<Prediction> predictions =
                predictionRepository.findByContributorId(contributorId);

        return predictions.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        prediction -> prediction.getThesis().getAsset()
                ))
                .entrySet()
                .stream()
                .map(entry -> {

                    String asset = entry.getKey();
                    List<Prediction> assetPredictions = entry.getValue();

                    int totalPredictions = assetPredictions.size();

                    int evaluatedPredictions = (int) assetPredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() != PredictionStatus.PENDING)
                            .count();

                    int correctPredictions = (int) assetPredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() == PredictionStatus.CORRECT)
                            .count();

                    int incorrectPredictions = (int) assetPredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() == PredictionStatus.INCORRECT)
                            .count();

                    double accuracy = evaluatedPredictions == 0
                            ? 0
                            : Math.round(
                            (correctPredictions * 10000.0)
                                    / evaluatedPredictions
                    ) / 100.0;

                    return new AssetPerformanceResponse(
                            asset,
                            totalPredictions,
                            evaluatedPredictions,
                            correctPredictions,
                            incorrectPredictions,
                            accuracy
                    );
                })
                .toList();
    }

    public List<DirectionPerformanceResponse> getDirectionPerformance(Long contributorId) {

        contributorRepository.findById(contributorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contributor not found"));

        List<Prediction> predictions =
                predictionRepository.findByContributorId(contributorId);

        return predictions.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        Prediction::getDirection
                ))
                .entrySet()
                .stream()
                .map(entry -> {

                    PredictionDirection direction = entry.getKey();
                    List<Prediction> directionPredictions = entry.getValue();

                    int totalPredictions = directionPredictions.size();

                    int evaluatedPredictions = (int) directionPredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() != PredictionStatus.PENDING)
                            .count();

                    int correctPredictions = (int) directionPredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() == PredictionStatus.CORRECT)
                            .count();

                    int incorrectPredictions = (int) directionPredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() == PredictionStatus.INCORRECT)
                            .count();

                    double accuracy = evaluatedPredictions == 0
                            ? 0
                            : Math.round(
                            (correctPredictions * 10000.0)
                                    / evaluatedPredictions
                    ) / 100.0;

                    return new DirectionPerformanceResponse(
                            direction,
                            totalPredictions,
                            evaluatedPredictions,
                            correctPredictions,
                            incorrectPredictions,
                            accuracy
                    );
                })
                .toList();
    }

    public List<ConfidencePerformanceResponse> getConfidencePerformance(
            Long contributorId) {

        contributorRepository.findById(contributorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contributor not found"));

        List<Prediction> predictions =
                predictionRepository.findByContributorId(contributorId);

        return predictions.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        prediction -> {

                            Double confidence = prediction.getConfidence();

                            if (confidence < 60) {
                                return "LOW";
                            } else if (confidence < 80) {
                                return "MEDIUM";
                            } else {
                                return "HIGH";
                            }
                        }
                ))
                .entrySet()
                .stream()
                .map(entry -> {

                    String confidenceRange = entry.getKey();
                    List<Prediction> confidencePredictions = entry.getValue();

                    int totalPredictions = confidencePredictions.size();

                    int evaluatedPredictions = (int) confidencePredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() != PredictionStatus.PENDING)
                            .count();

                    int correctPredictions = (int) confidencePredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() == PredictionStatus.CORRECT)
                            .count();

                    int incorrectPredictions = (int) confidencePredictions.stream()
                            .filter(prediction ->
                                    prediction.getStatus() == PredictionStatus.INCORRECT)
                            .count();

                    double accuracy = evaluatedPredictions == 0
                            ? 0
                            : Math.round(
                            (correctPredictions * 10000.0)
                                    / evaluatedPredictions
                    ) / 100.0;

                    return new ConfidencePerformanceResponse(
                            confidenceRange,
                            totalPredictions,
                            evaluatedPredictions,
                            correctPredictions,
                            incorrectPredictions,
                            accuracy
                    );
                })
                .filter(response ->
                        response.getTotalPredictions() > 0)
                .toList();
    }

    private String getConfidenceRange(Double confidence) {

        if (confidence < 60) {
            return "LOW";
        }

        if (confidence < 80) {
            return "MEDIUM";
        }

        return "HIGH";
    }

    public List<RecentPerformanceResponse> getRecentPerformance(
            Long contributorId) {

        contributorRepository.findById(contributorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contributor not found"));

        List<Prediction> predictions =
                predictionRepository.findByContributorId(contributorId);

        List<Prediction> sortedPredictions = predictions.stream()
                .sorted((a, b) ->
                        b.getCreatedAt().compareTo(a.getCreatedAt()))
                .toList();

        return List.of(
                calculateRecentPerformance(
                        "LAST_5",
                        sortedPredictions,
                        5
                ),
                calculateRecentPerformance(
                        "LAST_10",
                        sortedPredictions,
                        10
                )
        );
    }

    private RecentPerformanceResponse calculateRecentPerformance(
            String period,
            List<Prediction> predictions,
            int limit) {

        List<Prediction> recentPredictions = predictions.stream()
                .limit(limit)
                .toList();

        int totalPredictions = recentPredictions.size();

        int evaluatedPredictions = (int) recentPredictions.stream()
                .filter(prediction ->
                        prediction.getStatus() != PredictionStatus.PENDING)
                .count();

        int correctPredictions = (int) recentPredictions.stream()
                .filter(prediction ->
                        prediction.getStatus() == PredictionStatus.CORRECT)
                .count();

        int incorrectPredictions = (int) recentPredictions.stream()
                .filter(prediction ->
                        prediction.getStatus() == PredictionStatus.INCORRECT)
                .count();

        double accuracy = evaluatedPredictions == 0
                ? 0
                : Math.round(
                (correctPredictions * 10000.0)
                        / evaluatedPredictions
        ) / 100.0;

        return new RecentPerformanceResponse(
                period,
                totalPredictions,
                evaluatedPredictions,
                correctPredictions,
                incorrectPredictions,
                accuracy
        );
    }

    public IndividualTrackRecordResponse getIndividualTrackRecord(
            Long contributorId) {

        TrackRecordResponse summary =
                getTrackRecord(contributorId);

        List<PredictionHistoryResponse> predictionHistory =
                getPredictionHistory(contributorId);

        List<AssetPerformanceResponse> assetPerformance =
                getAssetPerformance(contributorId);

        List<DirectionPerformanceResponse> directionPerformance =
                getDirectionPerformance(contributorId);

        List<ConfidencePerformanceResponse> confidencePerformance =
                getConfidencePerformance(contributorId);

        List<RecentPerformanceResponse> recentPerformance =
                getRecentPerformance(contributorId);

        return new IndividualTrackRecordResponse(
                summary,
                predictionHistory,
                assetPerformance,
                directionPerformance,
                confidencePerformance,
                recentPerformance
        );
    }


}