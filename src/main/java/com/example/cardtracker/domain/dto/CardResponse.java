package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class CardResponse {
    private Long id;
    private String gameCode;
    private String setCode;
    private String name;
    private String cleanName;
    private String cardNumber;
    private String rarity;
    private String cardType;
    private String imageUrl;
    private String productUrl;
    private Map<String, String> attributes;
}