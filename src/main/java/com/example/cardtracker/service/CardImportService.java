package com.example.cardtracker.service;

import com.example.cardtracker.domain.entity.Card;
import com.example.cardtracker.domain.entity.CardAttribute;
import com.example.cardtracker.domain.entity.ImportSource;
import com.example.cardtracker.repository.CardRepository;
import com.example.cardtracker.repository.ImportSourceRepository;
import com.example.cardtracker.service.provider.*;
import com.example.cardtracker.support.client.RemoteJsonFetcher;
import com.example.cardtracker.support.exception.ImportException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class CardImportService {

    private final ImportSourceRepository importSourceRepository;
    private final CardRepository cardRepository;
    private final RemoteJsonFetcher remoteJsonFetcher;
    private final Map<ImportProviderType, CardImportProvider> providers;

    public CardImportService(ImportSourceRepository importSourceRepository,
                             CardRepository cardRepository,
                             RemoteJsonFetcher remoteJsonFetcher,
                             List<CardImportProvider> providerList) {
        this.importSourceRepository = importSourceRepository;
        this.cardRepository = cardRepository;
        this.remoteJsonFetcher = remoteJsonFetcher;
        this.providers = providerList.stream()
                .collect(Collectors.toMap(CardImportProvider::getProviderType, Function.identity()));
    }

    @Transactional
    public int importBySourceId(Long importSourceId) {
        ImportSource source = importSourceRepository.findById(importSourceId)
                .orElseThrow(() -> new ImportException("Import source not found: " + importSourceId));

        String rawJson = remoteJsonFetcher.fetchJson(source.getSourceUrl());

        ImportProviderType providerType = ImportProviderType.valueOf(source.getProviderType());
        CardImportProvider provider = providers.get(providerType);

        if (provider == null) {
            throw new ImportException("No provider found for type: " + providerType);
        }

        List<ImportedCard> importedCards = provider.parse(
                ImportPayload.builder()
                        .rawJson(rawJson)
                        .sourceUrl(source.getSourceUrl())
                        .alias(source.getAlias())
                        .setCode(source.getSetCode())
                        .build()
        );

        for (ImportedCard importedCard : importedCards) {
            Card card = cardRepository.findByGame_IdAndExternalProductId(
                            source.getGame().getId(),
                            importedCard.getExternalProductId()
                    )
                    .orElseGet(Card::new);

            card.setGame(source.getGame());
            card.setCardSet(source.getCardSet());
            card.setExternalProductId(importedCard.getExternalProductId());
            card.setName(importedCard.getName());
            card.setCleanName(importedCard.getCleanName());
            card.setCardNumber(importedCard.getCardNumber());
            card.setRarity(importedCard.getRarity());
            card.setCardType(importedCard.getCardType());
            card.setImageUrl(importedCard.getImageUrl());
            card.setProductUrl(importedCard.getProductUrl());
            card.setReleaseDate(importedCard.getReleaseDate());
            card.setRawPayload(importedCard.getRawPayload());
            card.setActive(true);

            card.getAttributes().clear();

            if (importedCard.getAttributes() != null) {
                for (ImportedCardAttribute attribute : importedCard.getAttributes()) {
                    CardAttribute entityAttribute = new CardAttribute();
                    entityAttribute.setCard(card);
                    entityAttribute.setAttributeName(attribute.getName());
                    entityAttribute.setDisplayName(attribute.getDisplayName());
                    entityAttribute.setAttributeValue(attribute.getValue());
                    card.getAttributes().add(entityAttribute);
                }
            }

            cardRepository.save(card);
        }

        source.setLastImportedAt(LocalDateTime.now());
        importSourceRepository.save(source);

        return importedCards.size();
    }
}