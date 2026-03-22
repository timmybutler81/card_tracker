package com.example.cardtracker.controller;

import com.example.cardtracker.domain.dto.CreateGameRequest;
import com.example.cardtracker.domain.dto.CreateImportSourceRequest;
import com.example.cardtracker.domain.dto.CreateSetRequest;
import com.example.cardtracker.domain.entity.CardSet;
import com.example.cardtracker.domain.entity.Game;
import com.example.cardtracker.domain.entity.ImportSource;
import com.example.cardtracker.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/games")
    public ResponseEntity<Game> createGame(@Valid @RequestBody CreateGameRequest request) {
        return ResponseEntity.ok(gameService.createGame(request.getName(), request.getCode()));
    }

    @PostMapping("/sets")
    public ResponseEntity<CardSet> createSet(@RequestBody CreateSetRequest request) {
        return ResponseEntity.ok(
                gameService.createSet(
                        request.getGameId(),
                        request.getName(),
                        request.getSetCode(),
                        request.getAlias()
                )
        );
    }

    @PostMapping("/import-sources")
    public ResponseEntity<ImportSource> createImportSource(@RequestBody CreateImportSourceRequest request) {
        return ResponseEntity.ok(
                gameService.createImportSource(
                        request.getGameId(),
                        request.getCardSetId(),
                        request.getAlias(),
                        request.getSetCode(),
                        request.getSourceUrl(),
                        request.getProviderType()
                )
        );
    }
}