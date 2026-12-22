package com.teja.trackrecord.service;

import com.teja.trackrecord.dto.ContributorRequest;
import com.teja.trackrecord.dto.ContributorResponse;
import com.teja.trackrecord.entity.Contributor;
import com.teja.trackrecord.repository.ContributorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContributorService {

    private final ContributorRepository contributorRepository;

    public ContributorService(ContributorRepository contributorRepository) {
        this.contributorRepository = contributorRepository;
    }

    public ContributorResponse createContributor(ContributorRequest request) {

        Contributor contributor = new Contributor();
        contributor.setName(request.getName());
        contributor.setUsername(request.getUsername());

        Contributor savedContributor = contributorRepository.save(contributor);

        return new ContributorResponse(
                savedContributor.getId(),
                savedContributor.getName(),
                savedContributor.getUsername(),
                savedContributor.getCreatedAt()
        );
    }

    public List<Contributor> getAllContributors() {
        return contributorRepository.findAll();
    }
}