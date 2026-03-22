package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ImportRunResponse {
    private Long id;
    private Long importSourceId;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String status;
    private Integer importedCount;
    private String errorMessage;
}