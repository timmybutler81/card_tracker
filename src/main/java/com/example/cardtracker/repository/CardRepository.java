package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.Card;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByGame_IdAndExternalProductId(Long gameId, String externalProductId);

    Page<Card> findByCardSet_Id(Long cardSetId, Pageable pageable);

    Page<Card> findByGame_Code(String gameCode, Pageable pageable);

    Page<Card> findByGame_CodeAndCardSet_SetCode(String gameCode, String setCode, Pageable pageable);

    Page<Card> findByGame_CodeAndNameContainingIgnoreCase(String gameCode, String name, Pageable pageable);

    Page<Card> findByGame_CodeAndCardSet_SetCodeAndNameContainingIgnoreCase(
            String gameCode,
            String setCode,
            String name,
            Pageable pageable
    );

    Page<Card> findByGame_CodeAndRarityIgnoreCase(String gameCode, String rarity, Pageable pageable);

    Page<Card> findByGame_CodeAndCardSet_SetCodeAndRarityIgnoreCase(
            String gameCode,
            String setCode,
            String rarity,
            Pageable pageable
    );

    Optional<Card> findByGame_CodeAndCardSet_SetCodeAndCardNumber(String gameCode, String setCode, String cardNumber);
}