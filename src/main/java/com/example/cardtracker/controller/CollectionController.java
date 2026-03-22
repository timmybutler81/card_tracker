package com.example.cardtracker.controller;

import com.example.cardtracker.domain.dto.CollectionItemResponse;
import com.example.cardtracker.domain.dto.CollectionWriteResponse;
import com.example.cardtracker.domain.dto.UpsertCollectionItemRequest;
import com.example.cardtracker.service.CollectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    private final CollectionService collectionService;

    public CollectionController(CollectionService collectionService) {
        this.collectionService = collectionService;
    }

    @PostMapping("/items")
    public ResponseEntity<CollectionWriteResponse> upsertCollectionItem(
            @RequestBody UpsertCollectionItemRequest request
    ) {
        return ResponseEntity.ok(
                collectionService.upsertCollectionItem(
                        request.getUsername(),
                        request.getDisplayName(),
                        request.getCardId(),
                        request.getQuantityOwned(),
                        request.getQuantityFoil(),
                        request.getQuantityAltArt(),
                        request.getNotes()
                )
        );
    }

    @GetMapping("/{username}")
    public ResponseEntity<List<CollectionItemResponse>> getCollection(@PathVariable String username) {
        return ResponseEntity.ok(collectionService.getCollectionByUsername(username));
    }
}