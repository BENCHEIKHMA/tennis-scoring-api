package com.example.tennisscoringapi.application.service;

import com.example.tennisscoringapi.domain.model.Game;

public interface GameService {

    /**
     * Calculates the score of a tennis game based on a sequence of points.
     */
    Game gameScore(String scoreSequence);
}
