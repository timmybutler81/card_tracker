package com.example.cardtracker.service.mapper;

import com.example.cardtracker.domain.dto.CollectionItemResponse;
import com.example.cardtracker.domain.dto.CollectionWriteResponse;
import com.example.cardtracker.domain.entity.CardAttribute;
import com.example.cardtracker.domain.entity.UserCollectionItem;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class CollectionMapper {

    public CollectionItemResponse toReadResponse(UserCollectionItem item) {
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
    }

    public CollectionWriteResponse toWriteResponse(UserCollectionItem item) {
        Map<String, String> attributes = new LinkedHashMap<>();
        for (CardAttribute attribute : item.getCard().getAttributes()) {
            attributes.put(attribute.getAttributeName(), attribute.getAttributeValue());
        }

        return CollectionWriteResponse.builder()
                .collectionItemId(item.getId())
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
    }
}