package com.teja.trackrecord.controller;

import com.teja.trackrecord.dto.OutcomeRequest;
import com.teja.trackrecord.dto.OutcomeResponse;
import com.teja.trackrecord.service.OutcomeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/outcomes")
public class OutcomeController {

    private final OutcomeService outcomeService;

    public OutcomeController(OutcomeService outcomeService) {
        this.outcomeService = outcomeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OutcomeResponse evaluatePrediction(
            @Valid @RequestBody OutcomeRequest request) {

        return outcomeService.evaluatePrediction(request);
    }
}