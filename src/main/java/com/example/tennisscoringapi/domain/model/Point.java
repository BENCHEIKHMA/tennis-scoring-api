package com.example.tennisscoringapi.domain.model;

/**
 * Represents the score of a tennis game at a specific point in time.
 */
public class Point {

    private String playerA;
    private String playerB;

    public Point(String playerAScore, String playerBScore) {
        this.playerA = playerAScore;
        this.playerB = playerBScore;
    }

    public String getPlayerA() {
        return playerA;
    }

    public String getPlayerB() {
        return playerB;
    }
}
