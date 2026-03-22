package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class CardSetResponse {
    private Long id;
    private Long gameId;
    private String gameCode;
    private String name;
    private String setCode;
    private String alias;
    private LocalDate releaseDate;
    private Boolean active;
}