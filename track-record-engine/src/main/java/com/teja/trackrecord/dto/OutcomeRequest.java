package com.teja.trackrecord.dto;

import jakarta.validation.constraints.NotNull;

public class OutcomeRequest {

    @NotNull(message = "Prediction ID is required")
    private Long predictionId;

    @NotNull(message = "Actual value is required")
    private Double actualValue;

    public OutcomeRequest() {
    }

    public Long getPredictionId() {
        return predictionId;
    }

    public void setPredictionId(Long predictionId) {
        this.predictionId = predictionId;
    }

    public Double getActualValue() {
        return actualValue;
    }

    public void setActualValue(Double actualValue) {
        this.actualValue = actualValue;
    }
}