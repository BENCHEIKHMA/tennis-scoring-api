package com.example.tennisscoringapi.adapter.input.rest;

import com.example.tennisscoringapi.adapter.input.rest.dto.GameRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for GameController.
 */
@SpringBootTest
@AutoConfigureMockMvc
public class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/game with valid sequence")
    public void shouldGameScoreWithValidSequence() throws Exception {
        // Given
        GameRequest request = new GameRequest("ABABAA");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.winner").value("A"))
                .andExpect(jsonPath("$.isGameOver").value(true))
                .andExpect(jsonPath("$.scores").isArray())
                .andExpect(jsonPath("$.scores.length()").value(5));
    }

    @Test
    @DisplayName("POST /api/game - winner B")
    public void shouldReturnWinnerB() throws Exception {
        // Given
        GameRequest request = new GameRequest("BBBB");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.winner").value("B"))
                .andExpect(jsonPath("$.isGameOver").value(true));
    }

    @Test
    @DisplayName("POST /api/game - Deuce")
    public void shouldGameScoreUntilDeuce() throws Exception {
        // Given
        GameRequest request = new GameRequest("ABABAB");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isDeuce").value(true))
                .andExpect(jsonPath("$.isGameOver").value(false));
    }

    @Test
    @DisplayName("POST /api/game - Advantage A")
    public void shouldGameScoreUntilAdvantageA() throws Exception {
        // Given
        GameRequest request = new GameRequest("ABABABA");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isAdvantageA").value(true))
                .andExpect(jsonPath("$.isGameOver").value(false));
    }


    @Test
    @DisplayName("POST /api/game with invalid sequence")
    public void shouldReturn400WithInvalidSequence() throws Exception {
        // Given
        GameRequest request = new GameRequest("ABAC");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/game with empty sequence")
    public void shouldReturn400WithEmptySequence() throws Exception {
        // Given
        GameRequest request = new GameRequest("");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/game without body")
    public void shouldReturn400WithoutBody() throws Exception {
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/game should return correct JSON structure")
    public void shouldReturnCorrectJsonStructure() throws Exception {
        // Given
        GameRequest request = new GameRequest("ABABAA");

        // When & Then
        mockMvc.perform(post("/api/game")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scores").isArray())
                .andExpect(jsonPath("$.isDeuce").isBoolean())
                .andExpect(jsonPath("$.isAdvantageA").isBoolean())
                .andExpect(jsonPath("$.isAdvantageB").isBoolean())
                .andExpect(jsonPath("$.isGameOver").isBoolean())
                .andExpect(jsonPath("$.winner").isString());
    }
}
