package com.example.cardtracker.service.provider;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ImportPayload {
    private String rawJson;
    private String sourceUrl;
    private String alias;
    private String setCode;
}