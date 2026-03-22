package com.example.cardtracker.service.mapper;

import com.example.cardtracker.domain.dto.CardSetResponse;
import com.example.cardtracker.domain.dto.GameResponse;
import com.example.cardtracker.domain.dto.ImportRunResponse;
import com.example.cardtracker.domain.dto.ImportSourceResponse;
import com.example.cardtracker.domain.entity.CardSet;
import com.example.cardtracker.domain.entity.Game;
import com.example.cardtracker.domain.entity.ImportRun;
import com.example.cardtracker.domain.entity.ImportSource;
import org.springframework.stereotype.Component;

@Component
public class AdminMapper {

    public GameResponse toResponse(Game game) {
        return GameResponse.builder()
                .id(game.getId())
                .name(game.getName())
                .code(game.getCode())
                .active(game.getActive())
                .build();
    }

    public CardSetResponse toResponse(CardSet cardSet) {
        return CardSetResponse.builder()
                .id(cardSet.getId())
                .gameId(cardSet.getGame().getId())
                .gameCode(cardSet.getGame().getCode())
                .name(cardSet.getName())
                .setCode(cardSet.getSetCode())
                .alias(cardSet.getAlias())
                .releaseDate(cardSet.getReleaseDate())
                .active(cardSet.getActive())
                .build();
    }

    public ImportSourceResponse toResponse(ImportSource source) {
        return ImportSourceResponse.builder()
                .id(source.getId())
                .gameId(source.getGame().getId())
                .cardSetId(source.getCardSet().getId())
                .alias(source.getAlias())
                .setCode(source.getSetCode())
                .sourceUrl(source.getSourceUrl())
                .providerType(source.getProviderType())
                .active(source.getActive())
                .lastImportedAt(source.getLastImportedAt())
                .build();
    }

    public ImportRunResponse toResponse(ImportRun importRun) {
        return ImportRunResponse.builder()
                .id(importRun.getId())
                .importSourceId(importRun.getImportSource().getId())
                .startedAt(importRun.getStartedAt())
                .completedAt(importRun.getCompletedAt())
                .status(importRun.getStatus())
                .importedCount(importRun.getImportedCount())
                .errorMessage(importRun.getErrorMessage())
                .build();
    }
}