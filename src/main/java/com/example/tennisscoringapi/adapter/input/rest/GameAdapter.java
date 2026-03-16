package com.example.tennisscoringapi.adapter.input.rest;

import com.example.tennisscoringapi.adapter.input.rest.constant.ExceptionMessage;
import com.example.tennisscoringapi.adapter.input.rest.dto.GameRequest;
import com.example.tennisscoringapi.adapter.input.rest.dto.GameResponse;
import com.example.tennisscoringapi.adapter.input.rest.mapper.GameMapper;
import com.example.tennisscoringapi.application.service.GameService;
import com.example.tennisscoringapi.domain.model.Game;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Objects;


/**
 * Adapter to handle game score sequence requests and responses.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class GameAdapter {

    private final GameService gameService;

    private final GameMapper mapper;

    /**
     * Handles the game score sequence request and returns the game response.
     */
    public GameResponse gameScoreSequence(GameRequest request) {
        try {
            log.info("Received game score sequence request: {}", request);
            validateRequest(request);
            String scoreSequence = request.scoreSequence();
            Game game = gameService.gameScore(scoreSequence);
            GameResponse response = mapper.toGameResponse(game);
            log.info("Successfully processed game score sequence request. Response: {}", response);
            return response;
        } catch (IllegalArgumentException e) {
            log.error("Validation error: {}", e.getMessage());
            throw e;
        }
    }

    /**
     * Validates the incoming game request.
     */
    private void validateRequest(GameRequest request) {
        if (Objects.isNull(request)) {
            log.error("Game request is null");
            throw new IllegalArgumentException(ExceptionMessage.REQUEST_NULL);
        }
        if (StringUtils.isEmpty(request.scoreSequence())) {
            log.error("Score sequence is null or empty");
            throw new IllegalArgumentException(ExceptionMessage.NULL_EMPTY_SCORE_SEQUENCE);
        }
    }
}
