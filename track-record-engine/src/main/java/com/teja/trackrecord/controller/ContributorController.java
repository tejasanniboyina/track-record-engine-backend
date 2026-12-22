package com.teja.trackrecord.controller;

import com.teja.trackrecord.dto.ContributorRequest;
import com.teja.trackrecord.dto.ContributorResponse;
import com.teja.trackrecord.entity.Contributor;
import com.teja.trackrecord.service.ContributorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contributors")
public class ContributorController {

    private final ContributorService contributorService;

    public ContributorController(ContributorService contributorService) {
        this.contributorService = contributorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContributorResponse createContributor(
            @Valid @RequestBody ContributorRequest request) {
        return contributorService.createContributor(request);
    }

    @GetMapping
    public List<Contributor> getAllContributors() {
        return contributorService.getAllContributors();
    }
}