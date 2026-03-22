package com.example.cardtracker.domain.dto;

import lombok.Data;

@Data
public class UpsertCollectionItemRequest {
    private String username;
    private String displayName;
    private Long cardId;
    private Integer quantityOwned;
    private Integer quantityFoil;
    private Integer quantityAltArt;
    private String notes;
}