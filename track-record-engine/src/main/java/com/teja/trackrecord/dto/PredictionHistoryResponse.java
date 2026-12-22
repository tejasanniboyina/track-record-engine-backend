package com.teja.trackrecord.dto;

import com.teja.trackrecord.entity.PredictionDirection;
import com.teja.trackrecord.entity.PredictionStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PredictionHistoryResponse {

    private Long predictionId;
    private Long thesisId;
    private String asset;
    private String predictionText;
    private PredictionDirection direction;
    private Double targetValue;
    private Double confidence;
    private LocalDate targetDate;
    private PredictionStatus status;
    private LocalDateTime createdAt;

    public PredictionHistoryResponse(
            Long predictionId,
            Long thesisId,
            String asset,
            String predictionText,
            PredictionDirection direction,
            Double targetValue,
            Double confidence,
            LocalDate targetDate,
            PredictionStatus status,
            LocalDateTime createdAt) {

        this.predictionId = predictionId;
        this.thesisId = thesisId;
        this.asset = asset;
        this.predictionText = predictionText;
        this.direction = direction;
        this.targetValue = targetValue;
        this.confidence = confidence;
        this.targetDate = targetDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getPredictionId() {
        return predictionId;
    }

    public Long getThesisId() {
        return thesisId;
    }

    public String getAsset() {
        return asset;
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
