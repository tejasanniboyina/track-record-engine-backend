package com.teja.trackrecord.service;

import com.teja.trackrecord.dto.ThesisRequest;
import com.teja.trackrecord.dto.ThesisResponse;
import com.teja.trackrecord.entity.Thesis;
import com.teja.trackrecord.repository.ThesisRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ThesisService {

    private final ThesisRepository thesisRepository;

    public ThesisService(ThesisRepository thesisRepository) {
        this.thesisRepository = thesisRepository;
    }

    public ThesisResponse createThesis(ThesisRequest request) {

        Thesis thesis = new Thesis();

        thesis.setTitle(request.getTitle());
        thesis.setDescription(request.getDescription());
        thesis.setAsset(request.getAsset());

        Thesis savedThesis = thesisRepository.save(thesis);

        return toResponse(savedThesis);
    }

    public List<ThesisResponse> getAllTheses() {

        return thesisRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ThesisResponse toResponse(Thesis thesis) {

        return new ThesisResponse(
                thesis.getId(),
                thesis.getTitle(),
                thesis.getDescription(),
                thesis.getAsset(),
                thesis.getStatus(),
                thesis.getCreatedAt()
        );
    }
}