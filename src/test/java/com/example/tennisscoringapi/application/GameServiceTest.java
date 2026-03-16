package com.example.tennisscoringapi.application;


import com.example.tennisscoringapi.application.service.GameService;
import com.example.tennisscoringapi.application.service.GameServiceImpl;
import com.example.tennisscoringapi.domain.model.Game;
import com.example.tennisscoringapi.domain.service.GameManagementServiceImpl;
import com.example.tennisscoringapi.domain.service.ScoreManagementServiceImpl;
import com.example.tennisscoringapi.domain.service.port.GameManagementService;
import com.example.tennisscoringapi.domain.service.port.ScoreManagementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for GameService.
 */
public class GameServiceTest {

    private GameService gameService;
    private GameManagementService gameManagement;

    @BeforeEach
    public void setUp() {
        ScoreManagementService calculator = new ScoreManagementServiceImpl();
        gameManagement = new GameManagementServiceImpl(calculator);
        gameService = new GameServiceImpl(gameManagement);
    }

    @Test
    @DisplayName("should return game successfully with sequence ABABAA")
    public void shouldReturnGameSuccessfully() {
        // When
        Game game = gameService.gameScore("ABABAA");

        // Then
        assertNotNull(game);
        assertTrue(game.isGameOver());
        assertEquals("A", game.getWinner());
    }

    @Test
    @DisplayName("should return game with all scores for sequence ABABAA")
    public void shouldReturnGameWithAllScores() {
        // When
        Game game = gameService.gameScore("ABABAA");

        // Then
        assertEquals(5, game.getScores().size());
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when sequence is null")
    public void shouldThrowWhenSequenceIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> gameService.gameScore(null));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when sequence is empty")
    public void shouldThrowWhenSequenceIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> gameService.gameScore(""));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when sequence contains invalid characters")
    public void shouldThrowWhenSequenceIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> gameService.gameScore("ABAC"));
    }
}
