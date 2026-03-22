package com.example.cardtracker.service.provider;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class ImportedCard {
    private String externalProductId;
    private String name;
    private String cleanName;
    private String cardNumber;
    private String rarity;
    private String cardType;
    private String imageUrl;
    private String productUrl;
    private LocalDate releaseDate;
    private String rawPayload;
    private List<ImportedCardAttribute> attributes;
}