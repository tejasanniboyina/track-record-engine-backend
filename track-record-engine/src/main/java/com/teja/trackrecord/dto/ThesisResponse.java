package com.teja.trackrecord.dto;

import com.teja.trackrecord.entity.ThesisStatus;

import java.time.LocalDateTime;

public class ThesisResponse {

    private Long id;
    private String title;
    private String description;
    private String asset;
    private ThesisStatus status;
    private LocalDateTime createdAt;

    public ThesisResponse() {
    }

    public ThesisResponse(
            Long id,
            String title,
            String description,
            String asset,
            ThesisStatus status,
            LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.asset = asset;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getAsset() {
        return asset;
    }

    public ThesisStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}