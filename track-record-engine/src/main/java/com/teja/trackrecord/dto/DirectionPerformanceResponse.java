package com.teja.trackrecord.dto;

import com.teja.trackrecord.entity.PredictionDirection;

public class DirectionPerformanceResponse {

    private PredictionDirection direction;
    private int totalPredictions;
    private int evaluatedPredictions;
    private int correctPredictions;
    private int incorrectPredictions;
    private double accuracy;

    public DirectionPerformanceResponse(
            PredictionDirection direction,
            int totalPredictions,
            int evaluatedPredictions,
            int correctPredictions,
            int incorrectPredictions,
            double accuracy) {

        this.direction = direction;
        this.totalPredictions = totalPredictions;
        this.evaluatedPredictions = evaluatedPredictions;
        this.correctPredictions = correctPredictions;
        this.incorrectPredictions = incorrectPredictions;
        this.accuracy = accuracy;
    }

    public PredictionDirection getDirection() {
        return direction;
    }

    public int getTotalPredictions() {
        return totalPredictions;
    }

    public int getEvaluatedPredictions() {
        return evaluatedPredictions;
    }

    public int getCorrectPredictions() {
        return correctPredictions;
    }

    public int getIncorrectPredictions() {
        return incorrectPredictions;
    }

    public double getAccuracy() {
        return accuracy;
    }
}