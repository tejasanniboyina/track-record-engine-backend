package com.teja.trackrecord.dto;

import java.util.List;

public class IndividualTrackRecordResponse {

    private TrackRecordResponse summary;
    private List<PredictionHistoryResponse> predictionHistory;
    private List<AssetPerformanceResponse> assetPerformance;
    private List<DirectionPerformanceResponse> directionPerformance;
    private List<ConfidencePerformanceResponse> confidencePerformance;
    private List<RecentPerformanceResponse> recentPerformance;

    public IndividualTrackRecordResponse(
            TrackRecordResponse summary,
            List<PredictionHistoryResponse> predictionHistory,
            List<AssetPerformanceResponse> assetPerformance,
            List<DirectionPerformanceResponse> directionPerformance,
            List<ConfidencePerformanceResponse> confidencePerformance,
            List<RecentPerformanceResponse> recentPerformance) {

        this.summary = summary;
        this.predictionHistory = predictionHistory;
        this.assetPerformance = assetPerformance;
        this.directionPerformance = directionPerformance;
        this.confidencePerformance = confidencePerformance;
        this.recentPerformance = recentPerformance;
    }

    public TrackRecordResponse getSummary() {
        return summary;
    }

    public List<PredictionHistoryResponse> getPredictionHistory() {
        return predictionHistory;
    }

    public List<AssetPerformanceResponse> getAssetPerformance() {
        return assetPerformance;
    }

    public List<DirectionPerformanceResponse> getDirectionPerformance() {
        return directionPerformance;
    }

    public List<ConfidencePerformanceResponse> getConfidencePerformance() {
        return confidencePerformance;
    }

    public List<RecentPerformanceResponse> getRecentPerformance() {
        return recentPerformance;
    }
}