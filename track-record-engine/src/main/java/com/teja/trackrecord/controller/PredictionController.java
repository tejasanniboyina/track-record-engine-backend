package com.teja.trackrecord.controller;

import com.teja.trackrecord.dto.PredictionRequest;
import com.teja.trackrecord.dto.PredictionResponse;
import com.teja.trackrecord.service.PredictionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predictions")
public class PredictionController {

    private final PredictionService predictionService;

    public PredictionController(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PredictionResponse createPrediction(
            @Valid @RequestBody PredictionRequest request) {

        return predictionService.createPrediction(request);
    }

    @GetMapping
    public List<PredictionResponse> getAllPredictions() {

        return predictionService.getAllPredictions();
    }
}
