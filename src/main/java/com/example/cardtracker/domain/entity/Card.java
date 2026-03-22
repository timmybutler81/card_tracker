package com.example.cardtracker.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "cards",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_cards_game_external", columnNames = {"game_id", "external_product_id"})
        }
)
@Getter
@Setter
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "card_set_id", nullable = false)
    private CardSet cardSet;

    @Column(name = "external_product_id", nullable = false, length = 100)
    private String externalProductId;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "clean_name", length = 255)
    private String cleanName;

    @Column(name = "card_number", length = 150)
    private String cardNumber;

    @Column(length = 100)
    private String rarity;

    @Column(name = "card_type", length = 100)
    private String cardType;

    @Column(name = "image_url", length = 1000)
    private String imageUrl;

    @Column(name = "product_url", length = 1000)
    private String productUrl;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Lob
    @Column(name = "raw_payload", columnDefinition = "LONGTEXT")
    private String rawPayload;

    @Column(nullable = false)
    private Boolean active = true;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CardAttribute> attributes = new ArrayList<>();
}