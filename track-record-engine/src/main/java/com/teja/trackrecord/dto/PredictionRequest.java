package com.teja.trackrecord.dto;

import com.teja.trackrecord.entity.PredictionDirection;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class PredictionRequest {

    @NotNull(message = "Thesis ID is required")
    private Long thesisId;

    @NotNull(message = "Contributor ID is required")
    private Long contributorId;

    @NotBlank(message = "Prediction text is required")
    @Size(max = 1000, message = "Prediction text must not exceed 1000 characters")
    private String predictionText;

    @NotNull(message = "Direction is required")
    private PredictionDirection direction;

    @NotNull(message = "Target value is required")
    private Double targetValue;

    @NotNull(message = "Confidence is required")
    @DecimalMin(value = "0.0", message = "Confidence cannot be below 0")
    @DecimalMax(value = "100.0", message = "Confidence cannot exceed 100")
    private Double confidence;

    @NotNull(message = "Target date is required")
    @Future(message = "Target date must be in the future")
    private LocalDate targetDate;

    public PredictionRequest() {
    }

    public Long getThesisId() {
        return thesisId;
    }

    public void setThesisId(Long thesisId) {
        this.thesisId = thesisId;
    }

    public Long getContributorId() {
        return contributorId;
    }

    public void setContributorId(Long contributorId) {
        this.contributorId = contributorId;
    }

    public String getPredictionText() {
        return predictionText;
    }

    public void setPredictionText(String predictionText) {
        this.predictionText = predictionText;
    }

    public PredictionDirection getDirection() {
        return direction;
    }

    public void setDirection(PredictionDirection direction) {
        this.direction = direction;
    }

    public Double getTargetValue() {
        return targetValue;
    }

    public void setTargetValue(Double targetValue) {
        this.targetValue = targetValue;
    }

    public Double getConfidence() {
        return confidence;
    }

    public void setConfidence(Double confidence) {
        this.confidence = confidence;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }
}