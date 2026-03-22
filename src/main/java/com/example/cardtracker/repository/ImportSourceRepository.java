package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.ImportSource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ImportSourceRepository extends JpaRepository<ImportSource, Long> {
    Optional<ImportSource> findByAlias(String alias);
}