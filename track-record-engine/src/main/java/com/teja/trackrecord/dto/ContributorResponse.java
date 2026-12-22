package com.teja.trackrecord.dto;

import java.time.LocalDateTime;

public class ContributorResponse {

    private Long id;
    private String name;
    private String username;
    private LocalDateTime createdAt;

    public ContributorResponse() {
    }

    public ContributorResponse(Long id, String name, String username, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}