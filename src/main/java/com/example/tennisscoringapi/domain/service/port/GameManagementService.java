package com.example.tennisscoringapi.domain.service.port;


import com.example.tennisscoringapi.domain.model.Game;

/**
 * Service interface for managing tennis games.
 */
public interface GameManagementService {

    /**
     * Calculates the score of a tennis game based on a sequence of points.
     */
    Game gameScore(String scoreSequence);
}
