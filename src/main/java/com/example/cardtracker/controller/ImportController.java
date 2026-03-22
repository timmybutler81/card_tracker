package com.example.cardtracker.controller;

import com.example.cardtracker.domain.dto.ImportBySourceRequest;
import com.example.cardtracker.domain.dto.ImportResponse;
import com.example.cardtracker.service.CardImportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    private final CardImportService cardImportService;

    public ImportController(CardImportService cardImportService) {
        this.cardImportService = cardImportService;
    }

    @PostMapping("/source")
    public ResponseEntity<ImportResponse> importBySource(@RequestBody ImportBySourceRequest request) {
        return ResponseEntity.ok(cardImportService.importBySourceId(request.getImportSourceId()));
    }
}