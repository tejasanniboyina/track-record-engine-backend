package com.teja.trackrecord.controller;

import com.teja.trackrecord.dto.*;
import com.teja.trackrecord.service.TrackRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contributors")
public class TrackRecordController {

    private final TrackRecordService trackRecordService;

    public TrackRecordController(TrackRecordService trackRecordService) {
        this.trackRecordService = trackRecordService;
    }

    @GetMapping("/{contributorId}/track-record")
    public IndividualTrackRecordResponse getTrackRecord(
            @PathVariable Long contributorId) {

        return trackRecordService.getIndividualTrackRecord(contributorId);
    }

    @GetMapping("/{contributorId}/prediction-history")
    public List<PredictionHistoryResponse> getPredictionHistory(
            @PathVariable Long contributorId) {

        return trackRecordService.getPredictionHistory(contributorId);
    }

    @GetMapping("/{contributorId}/asset-performance")
    public List<AssetPerformanceResponse> getAssetPerformance(
            @PathVariable Long contributorId) {

        return trackRecordService.getAssetPerformance(contributorId);
    }

    @GetMapping("/{contributorId}/direction-performance")
    public List<DirectionPerformanceResponse> getDirectionPerformance(
            @PathVariable Long contributorId) {

        return trackRecordService.getDirectionPerformance(contributorId);
    }

    @GetMapping("/{contributorId}/confidence-performance")
    public List<ConfidencePerformanceResponse> getConfidencePerformance(
            @PathVariable Long contributorId) {

        return trackRecordService.getConfidencePerformance(contributorId);
    }

    @GetMapping("/{contributorId}/recent-performance")
    public List<RecentPerformanceResponse> getRecentPerformance(
            @PathVariable Long contributorId) {

        return trackRecordService.getRecentPerformance(contributorId);
    }
}