package com.example.cardtracker.service.mapper;

import com.example.cardtracker.domain.dto.CardResponse;
import com.example.cardtracker.domain.entity.Card;
import com.example.cardtracker.domain.entity.CardAttribute;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class CardMapper {

    public CardResponse toResponse(Card card) {
        Map<String, String> attributes = new LinkedHashMap<>();

        for (CardAttribute attribute : card.getAttributes()) {
            attributes.put(attribute.getAttributeName(), attribute.getAttributeValue());
        }

        return CardResponse.builder()
                .id(card.getId())
                .gameCode(card.getGame().getCode())
                .setCode(card.getCardSet().getSetCode())
                .name(card.getName())
                .cleanName(card.getCleanName())
                .cardNumber(card.getCardNumber())
                .rarity(card.getRarity())
                .cardType(card.getCardType())
                .imageUrl(card.getImageUrl())
                .productUrl(card.getProductUrl())
                .attributes(attributes)
                .build();
    }
}