package com.example.cardtracker.service;

import com.example.cardtracker.domain.entity.ImportSource;
import com.example.cardtracker.repository.ImportSourceRepository;
import com.example.cardtracker.support.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ImportSourceService {

    private final ImportSourceRepository importSourceRepository;

    public ImportSourceService(ImportSourceRepository importSourceRepository) {
        this.importSourceRepository = importSourceRepository;
    }

    public ImportSource getById(Long id) {
        return importSourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Import source not found: " + id));
    }
}