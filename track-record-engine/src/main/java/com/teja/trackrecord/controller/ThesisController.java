package com.teja.trackrecord.controller;

import com.teja.trackrecord.dto.ThesisRequest;
import com.teja.trackrecord.dto.ThesisResponse;
import com.teja.trackrecord.service.ThesisService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theses")
public class ThesisController {

    private final ThesisService thesisService;

    public ThesisController(ThesisService thesisService) {
        this.thesisService = thesisService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ThesisResponse createThesis(
            @Valid @RequestBody ThesisRequest request) {

        return thesisService.createThesis(request);
    }

    @GetMapping
    public List<ThesisResponse> getAllTheses() {

        return thesisService.getAllTheses();
    }
}