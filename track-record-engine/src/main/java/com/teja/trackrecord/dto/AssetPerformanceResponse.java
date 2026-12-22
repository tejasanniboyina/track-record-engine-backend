package com.teja.trackrecord.dto;

public class AssetPerformanceResponse {

    private String asset;
    private int totalPredictions;
    private int evaluatedPredictions;
    private int correctPredictions;
    private int incorrectPredictions;
    private double accuracy;

    public AssetPerformanceResponse(
            String asset,
            int totalPredictions,
            int evaluatedPredictions,
            int correctPredictions,
            int incorrectPredictions,
            double accuracy) {

        this.asset = asset;
        this.totalPredictions = totalPredictions;
        this.evaluatedPredictions = evaluatedPredictions;
        this.correctPredictions = correctPredictions;
        this.incorrectPredictions = incorrectPredictions;
        this.accuracy = accuracy;
    }

    public String getAsset() {
        return asset;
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