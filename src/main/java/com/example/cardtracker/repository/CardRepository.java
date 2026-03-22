package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {
    Optional<Card> findByGame_IdAndExternalProductId(Long gameId, String externalProductId);
    List<Card> findByCardSet_Id(Long cardSetId);
}