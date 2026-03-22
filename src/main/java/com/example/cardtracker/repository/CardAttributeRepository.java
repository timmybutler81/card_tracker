package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.CardAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardAttributeRepository extends JpaRepository<CardAttribute, Long> {
}