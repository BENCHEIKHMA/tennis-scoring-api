package com.example.tennisscoringapi.adapter.input.rest.mapper;

import com.example.tennisscoringapi.adapter.input.rest.dto.GameResponse;
import com.example.tennisscoringapi.adapter.input.rest.dto.PointDTO;
import com.example.tennisscoringapi.domain.model.Game;
import org.springframework.stereotype.Component;

/**
 * Mapper to convert Game domain model to Game DTO.
 */
@Component
public class GameMapper {

    /**
     * Converts a Game domain model to a GameResponse DTO.
     */
    public GameResponse toGameResponse(Game game) {
        return new GameResponse(
                game.getScores().stream()
                        .map(score -> new PointDTO(score.getPlayerA(), score.getPlayerB()))
                        .toList(),
                game.isDeuce(),
                game.isAdvantageA(),
                game.isAdvantageB(),
                game.isGameOver(),
                game.getWinner()
        );
    }
}
