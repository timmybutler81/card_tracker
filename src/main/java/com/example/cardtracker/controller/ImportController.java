package com.example.cardtracker.controller;

import com.example.cardtracker.domain.dto.ImportBySourceRequest;
import com.example.cardtracker.service.CardImportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    private final CardImportService cardImportService;

    public ImportController(CardImportService cardImportService) {
        this.cardImportService = cardImportService;
    }

    @PostMapping("/source")
    public ResponseEntity<Map<String, Object>> importBySource(@RequestBody ImportBySourceRequest request) {
        int importedCount = cardImportService.importBySourceId(request.getImportSourceId());
        return ResponseEntity.ok(Map.of(
                "success", true,
                "importedCount", importedCount
        ));
    }
}