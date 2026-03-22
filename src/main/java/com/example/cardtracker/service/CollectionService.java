package com.example.cardtracker.service;

import com.example.cardtracker.domain.dto.CollectionItemResponse;
import com.example.cardtracker.domain.entity.AppUser;
import com.example.cardtracker.domain.entity.Card;
import com.example.cardtracker.domain.entity.CardAttribute;
import com.example.cardtracker.domain.entity.UserCollectionItem;
import com.example.cardtracker.repository.AppUserRepository;
import com.example.cardtracker.repository.CardRepository;
import com.example.cardtracker.repository.UserCollectionItemRepository;
import com.example.cardtracker.support.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CollectionService {

    private final AppUserRepository appUserRepository;
    private final CardRepository cardRepository;
    private final UserCollectionItemRepository userCollectionItemRepository;

    public CollectionService(AppUserRepository appUserRepository,
                             CardRepository cardRepository,
                             UserCollectionItemRepository userCollectionItemRepository) {
        this.appUserRepository = appUserRepository;
        this.cardRepository = cardRepository;
        this.userCollectionItemRepository = userCollectionItemRepository;
    }

    @Transactional
    public UserCollectionItem upsertCollectionItem(String username,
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

        return userCollectionItemRepository.save(item);
    }

    @Transactional(readOnly = true)
    public List<CollectionItemResponse> getCollectionByUsername(String username) {
        List<UserCollectionItem> items = userCollectionItemRepository.findByUser_Username(username);

        return items.stream().map(item -> {
            Map<String, String> attributes = new LinkedHashMap<>();
            for (CardAttribute attribute : item.getCard().getAttributes()) {
                attributes.put(attribute.getAttributeName(), attribute.getAttributeValue());
            }

            return CollectionItemResponse.builder()
                    .username(item.getUser().getUsername())
                    .cardId(item.getCard().getId())
                    .cardName(item.getCard().getName())
                    .cardNumber(item.getCard().getCardNumber())
                    .rarity(item.getCard().getRarity())
                    .quantityOwned(item.getQuantityOwned())
                    .quantityFoil(item.getQuantityFoil())
                    .quantityAltArt(item.getQuantityAltArt())
                    .notes(item.getNotes())
                    .attributes(attributes)
                    .build();
        }).toList();
    }
}