package com.teja.trackrecord.dto;

public class RecentPerformanceResponse {

    private String period;
    private int totalPredictions;
    private int evaluatedPredictions;
    private int correctPredictions;
    private int incorrectPredictions;
    private double accuracy;

    public RecentPerformanceResponse(
            String period,
            int totalPredictions,
            int evaluatedPredictions,
            int correctPredictions,
            int incorrectPredictions,
            double accuracy) {

        this.period = period;
        this.totalPredictions = totalPredictions;
        this.evaluatedPredictions = evaluatedPredictions;
        this.correctPredictions = correctPredictions;
        this.incorrectPredictions = incorrectPredictions;
        this.accuracy = accuracy;
    }

    public String getPeriod() {
        return period;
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