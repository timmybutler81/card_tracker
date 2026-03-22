package com.example.cardtracker.domain.dto;

import lombok.Data;

@Data
public class CreateImportSourceRequest {
    private Long gameId;
    private Long cardSetId;
    private String alias;
    private String setCode;
    private String sourceUrl;
    private String providerType;
}