package com.example.tennisscoringapi.adapter.input.rest.dto;

import java.util.List;

/**
 * DTO for game score response.
 */
public record GameResponse(
        List<PointDTO> scores,
        boolean isDeuce,
        boolean isAdvantageA,
        boolean isAdvantageB,
        boolean isGameOver,
        String winner
) {}
