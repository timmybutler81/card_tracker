package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.ImportRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImportRunRepository extends JpaRepository<ImportRun, Long> {
    List<ImportRun> findTop20ByImportSource_IdOrderByStartedAtDesc(Long importSourceId);
}