package com.example.cardtracker.controller;

import com.example.cardtracker.domain.dto.CardResponse;
import com.example.cardtracker.service.CardService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping
    public ResponseEntity<Page<CardResponse>> searchCards(
            @RequestParam(required = false) String gameCode,
            @RequestParam(required = false) String setCode,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String rarity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "25") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return ResponseEntity.ok(
                cardService.searchCards(gameCode, setCode, name, rarity, page, size, sortBy, direction)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardResponse> getCardById(@PathVariable Long id) {
        return ResponseEntity.ok(cardService.getCardById(id));
    }

    @GetMapping("/lookup")
    public ResponseEntity<CardResponse> getByGameSetNumber(
            @RequestParam String gameCode,
            @RequestParam String setCode,
            @RequestParam String cardNumber
    ) {
        return ResponseEntity.ok(cardService.getCardByGameSetNumber(gameCode, setCode, cardNumber));
    }
}