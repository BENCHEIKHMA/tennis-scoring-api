package com.example.tennisscoringapi.domain.service;

import com.example.tennisscoringapi.domain.constant.ExceptionMessage;
import com.example.tennisscoringapi.domain.model.Game;
import com.example.tennisscoringapi.domain.service.port.GameManagementService;

/**
 * Implementation of the GameManagementService interface that calculates the score of a tennis game based on a sequence of points.
 */
public class GameManagementServiceImpl implements GameManagementService {

    private static final String VALID_SEQUENCE_PATTERN = "[AB]+";

    @Override
    public Game gameScore(String scoreSequence) {
        validateSequence(scoreSequence);
        Game game = new Game();
        for (char c : scoreSequence.toCharArray()) {
            game.addPoint(c);
            if (game.isGameOver()) {
                break;
            }
        }
        return game;
    }

    private void validateSequence(String sequence) {
        if (sequence == null || sequence.isEmpty() || !sequence.matches(VALID_SEQUENCE_PATTERN)) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_SCORE_SEQUENCE);
        }
    }
}
