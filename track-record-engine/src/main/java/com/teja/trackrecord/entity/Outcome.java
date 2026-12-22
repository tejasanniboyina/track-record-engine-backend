package com.teja.trackrecord.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "outcomes")
public class Outcome {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prediction_id", nullable = false, unique = true)
    private Prediction prediction;

    @Column(nullable = false)
    private Double actualValue;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OutcomeResult result;

    @Column(nullable = false, updatable = false)
    private LocalDateTime evaluatedAt;

    @PrePersist
    protected void onCreate() {
        evaluatedAt = LocalDateTime.now();
    }

    public Outcome() {
    }

    public Long getId() {
        return id;
    }

    public Prediction getPrediction() {
        return prediction;
    }

    public void setPrediction(Prediction prediction) {
        this.prediction = prediction;
    }

    public Double getActualValue() {
        return actualValue;
    }

    public void setActualValue(Double actualValue) {
        this.actualValue = actualValue;
    }

    public OutcomeResult getResult() {
        return result;
    }

    public void setResult(OutcomeResult result) {
        this.result = result;
    }

    public LocalDateTime getEvaluatedAt() {
        return evaluatedAt;
    }
}