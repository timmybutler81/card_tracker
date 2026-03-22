package com.example.cardtracker.service.provider;

import java.util.List;

public interface CardImportProvider {
    ImportProviderType getProviderType();
    List<ImportedCard> parse(ImportPayload payload);
}