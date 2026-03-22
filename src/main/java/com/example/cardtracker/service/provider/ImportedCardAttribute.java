package com.example.cardtracker.service.provider;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ImportedCardAttribute {
    private String name;
    private String displayName;
    private String value;
}