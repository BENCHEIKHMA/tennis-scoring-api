package com.example.tennisscoringapi.domain.model;

/**
 * Represents the score of a tennis game at a specific point in time.
 */
public class Point {

    private String playerA;
    private String playerB;

    private int pointsA;
    private int pointsB;

    public Point(int pointsA, int pointsB, String playerAScore, String playerBScore) {
        this.pointsA = pointsA;
        this.pointsB = pointsB;
        this.playerA = playerAScore;
        this.playerB = playerBScore;
    }

    public Point(int pointsA, int pointsB) {
        this.pointsA = pointsA;
        this.pointsB = pointsB;
    }

    public Point() {
    }

    public Point createPoint(int pointsA, int pointsB, boolean isAdvantageA, boolean isAdvantageB) {
        return new Point(
                pointsA,
                pointsB,
                toTennisPoints(pointsA, isAdvantageA),
                toTennisPoints(pointsB, isAdvantageB)
        );
    }

    private String toTennisPoints(int points, boolean isAdvantage) {
        if (isAdvantage) {
            return "A";
        } else {
            switch (points) {
                case 0:
                    return "0";
                case 1:
                    return "15";
                case 2:
                    return "30";
                default:
                    return "40";
            }
        }
    }

    public String getPlayerA() {
        return playerA;
    }

    public String getPlayerB() {
        return playerB;
    }

    public int getPointsA() {
        return pointsA;
    }

    public int getPointsB() {
        return pointsB;
    }
}
