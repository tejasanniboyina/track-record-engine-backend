package com.teja.trackrecord.repository;

import com.teja.trackrecord.entity.Contributor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContributorRepository extends JpaRepository<Contributor, Long> {
}