package com.teja.trackrecord.repository;

import com.teja.trackrecord.entity.Thesis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ThesisRepository extends JpaRepository<Thesis, Long> {
}