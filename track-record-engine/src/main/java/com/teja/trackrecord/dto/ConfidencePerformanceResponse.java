package com.teja.trackrecord.dto;

public class ConfidencePerformanceResponse {

    private String confidenceRange;
    private int totalPredictions;
    private int evaluatedPredictions;
    private int correctPredictions;
    private int incorrectPredictions;
    private double accuracy;

    public ConfidencePerformanceResponse(
            String confidenceRange,
            int totalPredictions,
            int evaluatedPredictions,
            int correctPredictions,
            int incorrectPredictions,
            double accuracy) {

        this.confidenceRange = confidenceRange;
        this.totalPredictions = totalPredictions;
        this.evaluatedPredictions = evaluatedPredictions;
        this.correctPredictions = correctPredictions;
        this.incorrectPredictions = incorrectPredictions;
        this.accuracy = accuracy;
    }

    public String getConfidenceRange() {
        return confidenceRange;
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