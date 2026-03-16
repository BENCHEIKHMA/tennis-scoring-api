package com.example.tennisscoringapi.domain.service.port;

import com.example.tennisscoringapi.domain.model.Point;

public interface ScoreManagementService {

    /**
     * Converts a point value to its corresponding tennis score representation.
     */
    String toTennisPoints(int points, boolean isAdvantage);

    /**
     * Creates a Point object representing the current score of the game based on the points and advantage status of both players.
     */
    Point createPoint(int pointsA, int pointsB, boolean isAdvantageA, boolean isAdvantageB);

    /**
     * Determines if the game has been won by either player based on their points.
     */
    boolean isGameWon(int pointsA, int pointsB);

    /**
     * Determines the winner of the game based on the points of both players.
     */
    String getWinner(int pointsA, int pointsB);

    /**
     * Determines if the game is in a deuce state based on the points of both players.
     */
    boolean isDeuce(int pointsA, int pointsB);

    /**
     * Determines if player A has the advantage based on the points of both players.
     */
    boolean hasAdvantageA(int pointsA, int pointsB);

    /**
     * Determines if player B has the advantage based on the points of both players.
     */
    boolean hasAdvantageB(int pointsA, int pointsB);

    /**
     * Validates the input sequence of points to ensure it only contains valid characters (A and B) and is not empty.
     */
    void validateSequence(String sequence);

}
