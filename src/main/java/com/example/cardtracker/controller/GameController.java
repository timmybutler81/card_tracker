package com.example.cardtracker.controller;

import com.example.cardtracker.domain.dto.*;
import com.example.cardtracker.domain.entity.CardSet;
import com.example.cardtracker.domain.entity.Game;
import com.example.cardtracker.domain.entity.ImportSource;
import com.example.cardtracker.service.GameService;
import com.example.cardtracker.service.mapper.AdminMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class GameController {

    private final GameService gameService;
    private final AdminMapper adminMapper;

    public GameController(GameService gameService, AdminMapper adminMapper) {
        this.gameService = gameService;
        this.adminMapper = adminMapper;
    }

    @PostMapping("/games")
    public ResponseEntity<GameResponse> createGame(@Valid @RequestBody CreateGameRequest request) {
        Game game = gameService.createGame(request.getName(), request.getCode());
        return ResponseEntity.ok(adminMapper.toResponse(game));
    }

    @PostMapping("/sets")
    public ResponseEntity<CardSetResponse> createSet(@RequestBody CreateSetRequest request) {
        CardSet cardSet = gameService.createSet(
                request.getGameId(),
                request.getName(),
                request.getSetCode(),
                request.getAlias()
        );
        return ResponseEntity.ok(adminMapper.toResponse(cardSet));
    }

    @PostMapping("/import-sources")
    public ResponseEntity<ImportSourceResponse> createImportSource(@RequestBody CreateImportSourceRequest request) {
        ImportSource source = gameService.createImportSource(
                request.getGameId(),
                request.getCardSetId(),
                request.getAlias(),
                request.getSetCode(),
                request.getSourceUrl(),
                request.getProviderType()
        );
        return ResponseEntity.ok(adminMapper.toResponse(source));
    }
}