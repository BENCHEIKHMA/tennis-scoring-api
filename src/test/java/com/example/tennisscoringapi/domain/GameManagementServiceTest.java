package com.example.tennisscoringapi.domain;

import com.example.tennisscoringapi.domain.model.Game;
import com.example.tennisscoringapi.domain.service.GameManagementServiceImpl;
import com.example.tennisscoringapi.domain.service.ScoreManagementServiceImpl;
import com.example.tennisscoringapi.domain.service.port.GameManagementService;
import com.example.tennisscoringapi.domain.service.port.ScoreManagementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Game Management Service")
public class GameManagementServiceTest {

    private GameManagementService gameManagement;
    private ScoreManagementService scoreManagement;

    @BeforeEach
    public void setUp() {
        scoreManagement = new ScoreManagementServiceImpl();
        gameManagement = new GameManagementServiceImpl(scoreManagement);
    }

    @Test
    @DisplayName("A win 4-0")
    public void shouldGameScoreWhere_A_Wins_4_0() {
        // When
        Game game = gameManagement.gameScore("AAAA");

        // Then
        assertTrue(game.isGameOver());
        assertEquals("A", game.getWinner());
        assertEquals(3, game.getScores().size());
    }

    @Test
    @DisplayName("B win 4-0")
    public void shouldGameScoreWhere_B_Wins_4_0() {
        // When
        Game game = gameManagement.gameScore("BBBB");

        // Then
        assertTrue(game.isGameOver());
        assertEquals("B", game.getWinner());
        assertEquals(3, game.getScores().size());
    }

    @Test
    @DisplayName("ABABAA")
    public void shouldGameScoreSequenceABABAA() {
        // When
        Game game = gameManagement.gameScore("ABABAA");

        // Then
        assertTrue(game.isGameOver());
        assertEquals("A", game.getWinner());
        assertEquals(5, game.getScores().size());
    }

    @Test
    @DisplayName("ABABAB (Deuce)")
    public void shouldGameScoreUntilDeuce() {
        // When
        Game game = gameManagement.gameScore("ABABAB");

        // Then
        assertFalse(game.isGameOver());
        assertTrue(game.isDeuce());
        assertEquals(6, game.getScores().size());
    }

    @Test
    @DisplayName("ABABABA (Advantage A)")
    public void shouldGameScoreUntilAdvantageA() {
        // When
        Game game = gameManagement.gameScore("ABABABA");

        // Then
        assertFalse(game.isGameOver());
        assertTrue(game.isAdvantageA());
        assertFalse(game.isDeuce());
        assertEquals(7, game.getScores().size());
    }

    @Test
    @DisplayName("ABABABB (Advantage B)")
    public void shouldGameScoreUntilAdvantageB() {
        // When
        Game game = gameManagement.gameScore("ABABABB");

        // Then
        assertFalse(game.isGameOver());
        assertTrue(game.isAdvantageB());
        assertFalse(game.isDeuce());
        assertEquals(7, game.getScores().size());
    }

    @Test
    @DisplayName("A win after advantage")
    public void shouldWinAfterAdvantage() {
        // When
        Game game = gameManagement.gameScore("ABABABAA");

        // Then
        assertTrue(game.isGameOver());
        assertEquals("A", game.getWinner());
        assertEquals(7, game.getScores().size());
    }


    @Test
    @DisplayName("should throw IllegalArgumentException for null sequence")
    public void shouldThrowWhenSequenceIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> gameManagement.gameScore(null));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for empty sequence")
    public void shouldThrowWhenSequenceIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> gameManagement.gameScore(""));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldThrowWhenSequenceIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> gameManagement.gameScore("ABAC"));
    }

    @Test
    @DisplayName("should have correct score progression for A wins")
    public void shouldHaveCorrectScoreProgression_A_Wins() {
        // When
        Game game = gameManagement.gameScore("AAAA");

        // Then
        var scores = game.getScores();
        assertEquals("15", scores.get(0).getPlayerA());
        assertEquals("30", scores.get(1).getPlayerA());
        assertEquals("40", scores.get(2).getPlayerA());
    }

    @Test
    @DisplayName("should have correct score progression for B wins")
    public void shouldHaveCorrectScoreProgression_ABAB() {
        // When
        Game game = gameManagement.gameScore("ABAB");

        // Then
        var scores = game.getScores();
        assertEquals("15", scores.get(0).getPlayerA()); // A: 15, B: 0
        assertEquals("15", scores.get(1).getPlayerA()); // A: 15, B: 15
        assertEquals("30", scores.get(2).getPlayerA()); // A: 30, B: 15
        assertEquals("30", scores.get(3).getPlayerA()); // A: 30, B: 30
    }
}
