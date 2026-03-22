package com.example.cardtracker.service;

import com.example.cardtracker.domain.entity.CardSet;
import com.example.cardtracker.domain.entity.Game;
import com.example.cardtracker.domain.entity.ImportSource;
import com.example.cardtracker.repository.CardSetRepository;
import com.example.cardtracker.repository.GameRepository;
import com.example.cardtracker.repository.ImportSourceRepository;
import com.example.cardtracker.support.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final CardSetRepository cardSetRepository;
    private final ImportSourceRepository importSourceRepository;

    public GameService(GameRepository gameRepository,
                       CardSetRepository cardSetRepository,
                       ImportSourceRepository importSourceRepository) {
        this.gameRepository = gameRepository;
        this.cardSetRepository = cardSetRepository;
        this.importSourceRepository = importSourceRepository;
    }

    @Transactional
    public Game createGame(String name, String code) {
        Game game = new Game();
        game.setName(name);
        game.setCode(code);
        game.setActive(true);
        return gameRepository.save(game);
    }

    @Transactional
    public CardSet createSet(Long gameId, String name, String setCode, String alias) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found: " + gameId));

        CardSet cardSet = new CardSet();
        cardSet.setGame(game);
        cardSet.setName(name);
        cardSet.setSetCode(setCode);
        cardSet.setAlias(alias);
        cardSet.setActive(true);
        return cardSetRepository.save(cardSet);
    }

    @Transactional
    public ImportSource createImportSource(Long gameId,
                                           Long cardSetId,
                                           String alias,
                                           String setCode,
                                           String sourceUrl,
                                           String providerType) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found: " + gameId));

        CardSet cardSet = cardSetRepository.findById(cardSetId)
                .orElseThrow(() -> new ResourceNotFoundException("Card set not found: " + cardSetId));

        ImportSource source = new ImportSource();
        source.setGame(game);
        source.setCardSet(cardSet);
        source.setAlias(alias);
        source.setSetCode(setCode);
        source.setSourceUrl(sourceUrl);
        source.setProviderType(providerType);
        source.setActive(true);
        return importSourceRepository.save(source);
    }
}