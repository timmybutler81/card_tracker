package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class CollectionWriteResponse {
    private Long collectionItemId;
    private String username;
    private Long cardId;
    private String cardName;
    private String cardNumber;
    private String rarity;
    private Integer quantityOwned;
    private Integer quantityFoil;
    private Integer quantityAltArt;
    private String notes;
    private Map<String, String> attributes;
}