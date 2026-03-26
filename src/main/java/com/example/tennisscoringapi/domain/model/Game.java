package com.example.tennisscoringapi.domain.model;

import com.example.tennisscoringapi.domain.constant.ExceptionMessage;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a tennis game, tracking the scores, deuce status, advantages, and game over state.
 */
public class Game {

    private List<Point> scores;
    private boolean isDeuce;
    private boolean isAdvantageA;
    private boolean isAdvantageB;
    private boolean isGameOver;
    String winner;

    public Game() {
        this.scores = new ArrayList<>();
        this.isDeuce = false;
        this.isAdvantageA = false;
        this.isAdvantageB = false;
        this.isGameOver = false;
        this.winner = null;
    }

    public void addPoint(char player) {
        int pointsA = 0;
        int pointsB = 0;

        if (!scores.isEmpty()) {
            pointsA = scores.getLast().getPointsA();
            pointsB = scores.getLast().getPointsB();
        }

        if (player == 'A') {
            pointsA++;
        } else if (player == 'B') {
            pointsB++;
        }

        updateGameState(pointsA, pointsB);
        if (isGameOver) {
            return;
        }
        Point point = new Point();
        scores.add(point.createPoint(pointsA, pointsB, isAdvantageA, isAdvantageB));
    }

    private void updateGameState(int pointsA, int pointsB) {
        isDeuce = pointsA >= 3 && pointsB >= 3 && pointsA == pointsB;
        isAdvantageA = pointsA >= 4 && pointsA - pointsB == 1;
        isAdvantageB = pointsB >= 4 && pointsB - pointsA == 1;
        isGameOver = (pointsA >= 4 && pointsA - pointsB >= 2) || (pointsB >= 4 && pointsB - pointsA >= 2);

        if (isGameOver) {
            winner = pointsA > pointsB ? "A" : "B";
        }
    }

    public List<Point> getScores() {
        return new ArrayList<>(scores);
    }

    public boolean isDeuce() {
        return isDeuce;
    }

    public boolean isAdvantageA() {
        return isAdvantageA;
    }

    public boolean isAdvantageB() {
        return isAdvantageB;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public String getWinner() {
        return winner;
    }

    public void addScore(Point score) {
        if (score == null) {
            throw new IllegalArgumentException(ExceptionMessage.NULL_SCORE);
        }
        this.scores.add(score);
    }

    public void setGameOver(boolean gameOver) {
        isGameOver = gameOver;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }
}

