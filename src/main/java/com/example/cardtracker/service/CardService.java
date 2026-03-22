package com.example.cardtracker.service;

import com.example.cardtracker.domain.dto.CardResponse;
import com.example.cardtracker.domain.entity.Card;
import com.example.cardtracker.repository.CardRepository;
import com.example.cardtracker.service.mapper.CardMapper;
import com.example.cardtracker.support.exception.ResourceNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final CardMapper cardMapper;

    public CardService(CardRepository cardRepository, CardMapper cardMapper) {
        this.cardRepository = cardRepository;
        this.cardMapper = cardMapper;
    }

    @Transactional(readOnly = true)
    public Page<CardResponse> searchCards(
            String gameCode,
            String setCode,
            String name,
            String rarity,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Card> cards;

        if (gameCode == null || gameCode.isBlank()) {
            cards = cardRepository.findAll(pageable);
        } else if (setCode != null && !setCode.isBlank() && name != null && !name.isBlank()) {
            cards = cardRepository.findByGame_CodeAndCardSet_SetCodeAndNameContainingIgnoreCase(
                    gameCode, setCode, name, pageable
            );
        } else if (name != null && !name.isBlank()) {
            cards = cardRepository.findByGame_CodeAndNameContainingIgnoreCase(gameCode, name, pageable);
        } else if (setCode != null && !setCode.isBlank() && rarity != null && !rarity.isBlank()) {
            cards = cardRepository.findByGame_CodeAndCardSet_SetCodeAndRarityIgnoreCase(
                    gameCode, setCode, rarity, pageable
            );
        } else if (rarity != null && !rarity.isBlank()) {
            cards = cardRepository.findByGame_CodeAndRarityIgnoreCase(gameCode, rarity, pageable);
        } else if (setCode != null && !setCode.isBlank()) {
            cards = cardRepository.findByGame_CodeAndCardSet_SetCode(gameCode, setCode, pageable);
        } else {
            cards = cardRepository.findByGame_Code(gameCode, pageable);
        }

        return cards.map(cardMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public CardResponse getCardById(Long id) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found: " + id));
        return cardMapper.toResponse(card);
    }

    @Transactional(readOnly = true)
    public CardResponse getCardByGameSetNumber(String gameCode, String setCode, String cardNumber) {
        Card card = cardRepository.findByGame_CodeAndCardSet_SetCodeAndCardNumber(gameCode, setCode, cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Card not found for game=" + gameCode + ", set=" + setCode + ", cardNumber=" + cardNumber
                ));
        return cardMapper.toResponse(card);
    }
}