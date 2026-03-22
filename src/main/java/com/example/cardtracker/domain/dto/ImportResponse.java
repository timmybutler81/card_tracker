package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ImportResponse {
    private Boolean success;
    private Integer importedCount;
    private ImportRunResponse importRun;
}