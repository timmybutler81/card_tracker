package com.example.cardtracker.domain.dto;

import lombok.Data;

@Data
public class CreateSetRequest {
    private Long gameId;
    private String name;
    private String setCode;
    private String alias;
}