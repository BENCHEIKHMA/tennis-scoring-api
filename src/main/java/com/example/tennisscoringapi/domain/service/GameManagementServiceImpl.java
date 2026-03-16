package com.example.tennisscoringapi.domain.service;

import com.example.tennisscoringapi.domain.model.Game;
import com.example.tennisscoringapi.domain.model.Point;
import com.example.tennisscoringapi.domain.service.port.GameManagementService;
import com.example.tennisscoringapi.domain.service.port.ScoreManagementService;

/**
 * Implementation of the GameManagementService interface that calculates the score of a tennis game based on a sequence of points.
 */
public class GameManagementServiceImpl implements GameManagementService {

    private final ScoreManagementService scoreManagement;

    public GameManagementServiceImpl(ScoreManagementService scoreManagement) {
        this.scoreManagement = scoreManagement;
    }

    @Override
    public Game gameScore(String scoreSequence) {

        scoreManagement.validateSequence(scoreSequence);

        Game game = createNewGame();

        int pointsA = 0;
        int pointsB = 0;

        for (char c : scoreSequence.toCharArray()) {
            if (c == 'A') {
                pointsA++;
            } else {
                pointsB++;
            }

            updateGameState(game, pointsA, pointsB);

            boolean isAdvA = scoreManagement.hasAdvantageA(pointsA, pointsB);
            boolean isAdvB = scoreManagement.hasAdvantageB(pointsA, pointsB);

            Point score = scoreManagement.createPoint(pointsA, pointsB, isAdvA, isAdvB);

            if (game.isGameOver()) {
                break;
            }

            game.addScore(score);
        }

        return game;
    }

    /**
     * Updates the game state based on the current points of both players.
     */
    private void updateGameState(Game game, int pointsA, int pointsB) {
        game.setDeuce(false);
        game.setAdvantageA(false);
        game.setAdvantageB(false);

        if (scoreManagement.isGameWon(pointsA, pointsB)) {
            game.setGameOver(true);
            game.setWinner(scoreManagement.getWinner(pointsA, pointsB));
        } else if (scoreManagement.hasAdvantageA(pointsA, pointsB)) {
            game.setAdvantageA(true);
        } else if (scoreManagement.hasAdvantageB(pointsA, pointsB)) {
            game.setAdvantageB(true);
        } else if (scoreManagement.isDeuce(pointsA, pointsB)) {
            game.setDeuce(true);
        }
    }

    /**
     * Create a new Game instance.
     */
    private Game createNewGame() {
        return new Game();
    }

}
