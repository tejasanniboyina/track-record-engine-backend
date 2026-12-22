package com.teja.trackrecord.dto;

public class TrackRecordResponse {

    private Long contributorId;
    private String contributorName;
    private int totalPredictions;
    private int correctPredictions;
    private int incorrectPredictions;
    private double accuracy;
    private double averageConfidence;

    public TrackRecordResponse(
            Long contributorId,
            String contributorName,
            int totalPredictions,
            int correctPredictions,
            int incorrectPredictions,
            double accuracy,
            double averageConfidence) {

        this.contributorId = contributorId;
        this.contributorName = contributorName;
        this.totalPredictions = totalPredictions;
        this.correctPredictions = correctPredictions;
        this.incorrectPredictions = incorrectPredictions;
        this.accuracy = accuracy;
        this.averageConfidence = averageConfidence;
    }

    public Long getContributorId() {
        return contributorId;
    }

    public String getContributorName() {
        return contributorName;
    }

    public int getTotalPredictions() {
        return totalPredictions;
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

    public double getAverageConfidence() {
        return averageConfidence;
    }
}