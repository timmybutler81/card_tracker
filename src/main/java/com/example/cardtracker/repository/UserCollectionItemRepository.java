package com.example.cardtracker.repository;

import com.example.cardtracker.domain.entity.UserCollectionItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserCollectionItemRepository extends JpaRepository<UserCollectionItem, Long> {
    Optional<UserCollectionItem> findByUser_UsernameAndCard_Id(String username, Long cardId);
    List<UserCollectionItem> findByUser_Username(String username);
}