package com.example.cardtracker.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "user_collection_items",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_collection_user_card", columnNames = {"user_id", "card_id"})
        }
)
@Getter
@Setter
public class UserCollectionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id", nullable = false)
    private Card card;

    @Column(name = "quantity_owned", nullable = false)
    private Integer quantityOwned = 0;

    @Column(name = "quantity_foil", nullable = false)
    private Integer quantityFoil = 0;

    @Column(name = "quantity_alt_art", nullable = false)
    private Integer quantityAltArt = 0;

    @Column(length = 500)
    private String notes;
}