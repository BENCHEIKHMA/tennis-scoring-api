package com.example.tennisscoringapi.domain.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    @DisplayName("should add points and update game state correctly")
    void shouldAddPointsAndUpdateGameState() {
        game.addPoint('A');
        game.addPoint('B');
        game.addPoint('A');
        game.addPoint('A');

        List<Point> scores = game.getScores();
        assertEquals(4, scores.size());
        assertFalse(game.isDeuce());
        assertFalse(game.isAdvantageB());
        assertFalse(game.isGameOver());
    }

    @Test
    @DisplayName("should detect deuce")
    void shouldDetectDeuce() {
        game.addPoint('A');
        game.addPoint('A');
        game.addPoint('A');
        game.addPoint('B');
        game.addPoint('B');
        game.addPoint('B');

        assertTrue(game.isDeuce());
        assertFalse(game.isAdvantageA());
        assertFalse(game.isAdvantageB());
        assertFalse(game.isGameOver());
    }

    @Test
    @DisplayName("should detect advantage for player A")
    void shouldDetectAdvantageA() {
        game.addPoint('A');
        game.addPoint('A');
        game.addPoint('A');
        game.addPoint('B');
        game.addPoint('B');
        game.addPoint('B');
        game.addPoint('A');

        assertTrue(game.isAdvantageA());
        assertFalse(game.isAdvantageB());
        assertFalse(game.isGameOver());
    }

    @Test
    @DisplayName("should detect game over and winner")
    void shouldDetectGameOverAndWinner() {
        game.addPoint('A');
        game.addPoint('A');
        game.addPoint('A');
        game.addPoint('A');

        assertTrue(game.isGameOver());
        assertEquals("A", game.getWinner());
    }

}
