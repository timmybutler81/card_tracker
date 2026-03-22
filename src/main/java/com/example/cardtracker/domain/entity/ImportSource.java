package com.example.cardtracker.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "import_sources")
@Getter
@Setter
public class ImportSource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "card_set_id", nullable = false)
    private CardSet cardSet;

    @Column(nullable = false, unique = true, length = 150)
    private String alias;

    @Column(name = "set_code", nullable = false, length = 100)
    private String setCode;

    @Column(name = "source_url", nullable = false, length = 1000)
    private String sourceUrl;

    @Column(name = "provider_type", nullable = false, length = 100)
    private String providerType;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "last_imported_at")
    private LocalDateTime lastImportedAt;
}