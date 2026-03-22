package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ImportSourceResponse {
    private Long id;
    private Long gameId;
    private Long cardSetId;
    private String alias;
    private String setCode;
    private String sourceUrl;
    private String providerType;
    private Boolean active;
    private LocalDateTime lastImportedAt;
}