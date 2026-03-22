package com.example.cardtracker.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GameResponse {
    private Long id;
    private String name;
    private String code;
    private Boolean active;
}