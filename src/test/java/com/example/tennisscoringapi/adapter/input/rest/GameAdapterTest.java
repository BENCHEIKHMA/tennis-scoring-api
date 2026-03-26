package com.example.tennisscoringapi.adapter.input.rest;

import com.example.tennisscoringapi.adapter.input.rest.dto.GameRequest;
import com.example.tennisscoringapi.adapter.input.rest.dto.GameResponse;
import com.example.tennisscoringapi.adapter.input.rest.dto.PointDTO;
import com.example.tennisscoringapi.adapter.input.rest.mapper.GameMapper;
import com.example.tennisscoringapi.application.service.GameService;
import com.example.tennisscoringapi.domain.model.Game;
import com.example.tennisscoringapi.domain.model.Point;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameAdapterTest {

    private GameAdapter adapter;

    @Mock
    private GameService gameService;

    @Mock
    private GameMapper mapper;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        adapter = new GameAdapter(gameService, mapper);
    }

    @Test
    @DisplayName("should process valid request and return correct response")
    public void shouldProcessValidRequest() {
        // Given
        GameRequest request = new GameRequest("ABABAA");
        Game mockGame = createMockGame();
        GameResponse expectedResponse = createMockGameResponse();

        when(gameService.gameScore(anyString())).thenReturn(mockGame);
        when(mapper.toGameResponse(mockGame)).thenReturn(expectedResponse);

        // When
        GameResponse response = adapter.gameScoreSequence(request);

        // Then
        assertNotNull(response);
        assertEquals("A", response.winner());
        assertTrue(response.isGameOver());
        verify(gameService).gameScore("ABABAA");
        verify(mapper).toGameResponse(mockGame);
    }

    @Test
    @DisplayName("should return mapped response with correct winner")
    public void shouldReturnMappedResponse() {
        // Given
        GameRequest request = new GameRequest("AAAA");
        Game mockGame = createMockGame();
        GameResponse expectedResponse = createMockGameResponse();

        when(gameService.gameScore(anyString())).thenReturn(mockGame);
        when(mapper.toGameResponse(mockGame)).thenReturn(expectedResponse);

        // When
        GameResponse response = adapter.gameScoreSequence(request);

        // Then
        assertEquals("A", response.winner());
    }


    @Test
    @DisplayName("should throw IllegalArgumentException when request is null")
    public void shouldThrowWhenRequestIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> adapter.gameScoreSequence(null));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when score sequence is null")
    public void shouldThrowWhenScoreSequenceIsNull() {
        // Given
        GameRequest request = new GameRequest(null);

        // When & Then
        assertThrows(IllegalArgumentException.class,
                () -> adapter.gameScoreSequence(request));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when score sequence is empty")
    public void shouldThrowWhenScoreSequenceIsEmpty() {
        // Given
        GameRequest request = new GameRequest("");

        // When & Then
        assertThrows(IllegalArgumentException.class,
                () -> adapter.gameScoreSequence(request));
    }


    @Test
    @DisplayName("should call GameService with correct parameter")
    public void shouldCallGameServiceWithCorrectParameter() {
        // Given
        GameRequest request = new GameRequest("ABABAA");
        Game mockGame = createMockGame();
        GameResponse expectedResponse = createMockGameResponse();

        when(gameService.gameScore(anyString())).thenReturn(mockGame);
        when(mapper.toGameResponse(mockGame)).thenReturn(expectedResponse);

        // When
        adapter.gameScoreSequence(request);

        // Then
        verify(gameService, times(1)).gameScore("ABABAA");
    }

    private Game createMockGame() {
        Game game = new Game();
        game.addScore(new Point(1, 0, "15", "0"));
        game.setWinner("A");
        game.setGameOver(true);
        return game;
    }
    private GameResponse createMockGameResponse() {
        GameResponse gameResponse = new GameResponse(List.of(new PointDTO("15", "0")),false, false, false, true, "A");
        return gameResponse;
    }
}

