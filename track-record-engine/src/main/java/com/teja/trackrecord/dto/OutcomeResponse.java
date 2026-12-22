package com.teja.trackrecord.dto;

import com.teja.trackrecord.entity.OutcomeResult;

import java.time.LocalDateTime;

public class OutcomeResponse {

    private Long id;
    private Long predictionId;
    private Double actualValue;
    private OutcomeResult result;
    private LocalDateTime evaluatedAt;

    public OutcomeResponse() {
    }

    public OutcomeResponse(
            Long id,
            Long predictionId,
            Double actualValue,
            OutcomeResult result,
            LocalDateTime evaluatedAt) {

        this.id = id;
        this.predictionId = predictionId;
        this.actualValue = actualValue;
        this.result = result;
        this.evaluatedAt = evaluatedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getPredictionId() {
        return predictionId;
    }

    public Double getActualValue() {
        return actualValue;
    }

    public OutcomeResult getResult() {
        return result;
    }

    public LocalDateTime getEvaluatedAt() {
        return evaluatedAt;
    }
}