package com.example.cardtracker.service.provider;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.cardtracker.support.exception.ImportException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class TcgPlayerProductsImportProvider implements CardImportProvider {

    private final ObjectMapper objectMapper;

    public TcgPlayerProductsImportProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public ImportProviderType getProviderType() {
        return ImportProviderType.TCGPLAYER_PRODUCTS;
    }

    @Override
    public List<ImportedCard> parse(ImportPayload payload) {
        try {
            JsonNode root = objectMapper.readTree(payload.getRawJson());
            JsonNode results = root.path("results");

            List<ImportedCard> importedCards = new ArrayList<>();

            if (!results.isArray()) {
                return importedCards;
            }

            for (JsonNode product : results) {
                JsonNode extendedData = product.path("extendedData");
                if (!isActualCard(extendedData)) {
                    continue;
                }

                String cardNumber = getExtendedValue(extendedData, "Number");
                String rarity = getExtendedValue(extendedData, "Rarity");
                String cardType = getExtendedValue(extendedData, "CardType");

                List<ImportedCardAttribute> attributes = new ArrayList<>();
                if (extendedData.isArray()) {
                    for (JsonNode attr : extendedData) {
                        attributes.add(
                                ImportedCardAttribute.builder()
                                        .name(attr.path("name").asText(null))
                                        .displayName(attr.path("displayName").asText(null))
                                        .value(attr.path("value").asText(null))
                                        .build()
                        );
                    }
                }

                LocalDate releaseDate = null;
                String releaseDateText = product.path("presaleInfo").path("releasedOn").asText(null);
                if (releaseDateText != null && !releaseDateText.isBlank()) {
                    releaseDate = LocalDate.parse(releaseDateText.substring(0, 10));
                }

                importedCards.add(
                        ImportedCard.builder()
                                .externalProductId(product.path("productId").asText())
                                .name(product.path("name").asText(null))
                                .cleanName(product.path("cleanName").asText(null))
                                .cardNumber(cardNumber)
                                .rarity(rarity)
                                .cardType(cardType)
                                .imageUrl(product.path("imageUrl").asText(null))
                                .productUrl(product.path("url").asText(null))
                                .releaseDate(releaseDate)
                                .rawPayload(product.toString())
                                .attributes(attributes)
                                .build()
                );
            }

            return importedCards;
        } catch (Exception e) {
            throw new ImportException("Failed to parse import payload", e);
        }
    }

    private boolean isActualCard(JsonNode extendedData) {
        if (!extendedData.isArray()) {
            return false;
        }

        boolean hasNumber = false;
        boolean hasCardType = false;

        Iterator<JsonNode> iterator = extendedData.iterator();
        while (iterator.hasNext()) {
            JsonNode attr = iterator.next();
            String name = attr.path("name").asText("");
            if ("Number".equals(name)) {
                hasNumber = true;
            }
            if ("CardType".equals(name)) {
                hasCardType = true;
            }
        }

        return hasNumber || hasCardType;
    }

    private String getExtendedValue(JsonNode extendedData, String attributeName) {
        if (!extendedData.isArray()) {
            return null;
        }

        for (JsonNode attr : extendedData) {
            if (attributeName.equals(attr.path("name").asText())) {
                return attr.path("value").asText(null);
            }
        }

        return null;
    }
}