package com.example.cardtracker.service;

import com.example.cardtracker.domain.dto.ImportResponse;
import com.example.cardtracker.domain.entity.Card;
import com.example.cardtracker.domain.entity.CardAttribute;
import com.example.cardtracker.domain.entity.ImportRun;
import com.example.cardtracker.domain.entity.ImportSource;
import com.example.cardtracker.repository.CardRepository;
import com.example.cardtracker.repository.ImportRunRepository;
import com.example.cardtracker.repository.ImportSourceRepository;
import com.example.cardtracker.service.mapper.AdminMapper;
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
    private final ImportRunRepository importRunRepository;
    private final CardRepository cardRepository;
    private final RemoteJsonFetcher remoteJsonFetcher;
    private final AdminMapper adminMapper;
    private final Map<ImportProviderType, CardImportProvider> providers;

    public CardImportService(ImportSourceRepository importSourceRepository,
                             ImportRunRepository importRunRepository,
                             CardRepository cardRepository,
                             RemoteJsonFetcher remoteJsonFetcher,
                             AdminMapper adminMapper,
                             List<CardImportProvider> providerList) {
        this.importSourceRepository = importSourceRepository;
        this.importRunRepository = importRunRepository;
        this.cardRepository = cardRepository;
        this.remoteJsonFetcher = remoteJsonFetcher;
        this.adminMapper = adminMapper;
        this.providers = providerList.stream()
                .collect(Collectors.toMap(CardImportProvider::getProviderType, Function.identity()));
    }

    @Transactional
    public ImportResponse importBySourceId(Long importSourceId) {
        ImportSource source = importSourceRepository.findById(importSourceId)
                .orElseThrow(() -> new ImportException("Import source not found: " + importSourceId));

        ImportRun run = new ImportRun();
        run.setImportSource(source);
        run.setStartedAt(LocalDateTime.now());
        run.setStatus("RUNNING");
        run.setImportedCount(0);
        run = importRunRepository.save(run);

        try {
            String rawJson = remoteJsonFetcher.fetchJson(source.getSourceUrl());
            run.setRawPayload(rawJson);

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

            run.setCompletedAt(LocalDateTime.now());
            run.setStatus("SUCCESS");
            run.setImportedCount(importedCards.size());
            run = importRunRepository.save(run);

            return ImportResponse.builder()
                    .success(true)
                    .importedCount(importedCards.size())
                    .importRun(adminMapper.toResponse(run))
                    .build();

        } catch (Exception e) {
            run.setCompletedAt(LocalDateTime.now());
            run.setStatus("FAILED");
            run.setErrorMessage(e.getMessage());
            run = importRunRepository.save(run);

            throw new ImportException("Import failed for source " + importSourceId + ": " + e.getMessage(), e);
        }
    }
}