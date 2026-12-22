package com.teja.trackrecord.dto;

import com.teja.trackrecord.entity.PredictionDirection;
import com.teja.trackrecord.entity.PredictionStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PredictionResponse {

    private Long id;
    private Long thesisId;
    private Long contributorId;
    private String predictionText;
    private PredictionDirection direction;
    private Double targetValue;
    private Double confidence;
    private LocalDate targetDate;
    private PredictionStatus status;
    private LocalDateTime createdAt;

    public PredictionResponse() {
    }

    public PredictionResponse(
            Long id,
            Long thesisId,
            Long contributorId,
            String predictionText,
            PredictionDirection direction,
            Double targetValue,
            Double confidence,
            LocalDate targetDate,
            PredictionStatus status,
            LocalDateTime createdAt) {

        this.id = id;
        this.thesisId = thesisId;
        this.contributorId = contributorId;
        this.predictionText = predictionText;
        this.direction = direction;
        this.targetValue = targetValue;
        this.confidence = confidence;
        this.targetDate = targetDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getThesisId() {
        return thesisId;
    }

    public Long getContributorId() {
        return contributorId;
    }

    public String getPredictionText() {
        return predictionText;
    }

    public PredictionDirection getDirection() {
        return direction;
    }

    public Double getTargetValue() {
        return targetValue;
    }

    public Double getConfidence() {
        return confidence;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public PredictionStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}