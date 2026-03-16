package com.example.tennisscoringapi.adapter.input.rest.dto;

/**
 * DTO for individual score in the game.
 */
public record PointDTO(
        String playerA,
        String playerB
) {}
