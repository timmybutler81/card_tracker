package com.example.cardtracker.service;

import com.example.cardtracker.domain.dto.CollectionItemResponse;
import com.example.cardtracker.domain.dto.CollectionWriteResponse;
import com.example.cardtracker.domain.entity.AppUser;
import com.example.cardtracker.domain.entity.Card;
import com.example.cardtracker.domain.entity.UserCollectionItem;
import com.example.cardtracker.repository.AppUserRepository;
import com.example.cardtracker.repository.CardRepository;
import com.example.cardtracker.repository.UserCollectionItemRepository;
import com.example.cardtracker.service.mapper.CollectionMapper;
import com.example.cardtracker.support.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CollectionService {

    private final AppUserRepository appUserRepository;
    private final CardRepository cardRepository;
    private final UserCollectionItemRepository userCollectionItemRepository;
    private final CollectionMapper collectionMapper;

    public CollectionService(AppUserRepository appUserRepository,
                             CardRepository cardRepository,
                             UserCollectionItemRepository userCollectionItemRepository,
                             CollectionMapper collectionMapper) {
        this.appUserRepository = appUserRepository;
        this.cardRepository = cardRepository;
        this.userCollectionItemRepository = userCollectionItemRepository;
        this.collectionMapper = collectionMapper;
    }

    @Transactional
    public CollectionWriteResponse upsertCollectionItem(String username,
                                                        String displayName,
                                                        Long cardId,
                                                        Integer quantityOwned,
                                                        Integer quantityFoil,
                                                        Integer quantityAltArt,
                                                        String notes) {
        AppUser user = appUserRepository.findByUsername(username)
                .orElseGet(() -> {
                    AppUser newUser = new AppUser();
                    newUser.setUsername(username);
                    newUser.setDisplayName(displayName != null ? displayName : username);
                    return appUserRepository.save(newUser);
                });

        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found: " + cardId));

        UserCollectionItem item = userCollectionItemRepository.findByUser_UsernameAndCard_Id(username, cardId)
                .orElseGet(UserCollectionItem::new);

        item.setUser(user);
        item.setCard(card);
        item.setQuantityOwned(quantityOwned != null ? quantityOwned : 0);
        item.setQuantityFoil(quantityFoil != null ? quantityFoil : 0);
        item.setQuantityAltArt(quantityAltArt != null ? quantityAltArt : 0);
        item.setNotes(notes);

        item = userCollectionItemRepository.save(item);

        return collectionMapper.toWriteResponse(item);
    }

    @Transactional(readOnly = true)
    public List<CollectionItemResponse> getCollectionByUsername(String username) {
        List<UserCollectionItem> items = userCollectionItemRepository.findByUser_Username(username);
        return items.stream().map(collectionMapper::toReadResponse).toList();
    }
}