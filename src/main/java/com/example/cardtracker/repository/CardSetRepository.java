package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.CardSet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CardSetRepository extends JpaRepository<CardSet, Long> {
    Optional<CardSet> findByGame_IdAndSetCode(Long gameId, String setCode);
    List<CardSet> findByGame_Id(Long gameId);
}