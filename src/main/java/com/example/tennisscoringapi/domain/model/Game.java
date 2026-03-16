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

    public void setDeuce(boolean deuce) {
        isDeuce = deuce;
    }

    public void setAdvantageA(boolean advantageA) {
        isAdvantageA = advantageA;
    }

    public void setAdvantageB(boolean advantageB) {
        isAdvantageB = advantageB;
    }

    public void setGameOver(boolean gameOver) {
        isGameOver = gameOver;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }
}

