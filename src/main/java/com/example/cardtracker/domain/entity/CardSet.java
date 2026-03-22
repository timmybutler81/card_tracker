package com.example.cardtracker.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "card_sets",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_card_sets_game_setcode", columnNames = {"game_id", "set_code"})
        }
)
@Getter
@Setter
public class CardSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "set_code", nullable = false, length = 100)
    private String setCode;

    @Column(length = 150)
    private String alias;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(nullable = false)
    private Boolean active = true;
}