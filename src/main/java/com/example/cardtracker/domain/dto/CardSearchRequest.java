package com.example.cardtracker.domain.dto;

import lombok.Data;

@Data
public class CardSearchRequest {
    private String gameCode;
    private String setCode;
    private String name;
    private String rarity;
    private int page = 0;
    private int size = 25;
    private String sortBy = "name";
    private String direction = "asc";
}