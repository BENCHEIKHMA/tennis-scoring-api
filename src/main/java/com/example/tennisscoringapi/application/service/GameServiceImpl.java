package com.example.tennisscoringapi.application.service;

import com.example.tennisscoringapi.application.constant.ExceptionMessage;
import com.example.tennisscoringapi.domain.model.Game;
import com.example.tennisscoringapi.domain.service.port.GameManagementService;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GameServiceImpl implements GameService {

    private final GameManagementService gameManagementService;

    /**
     * Delegates the processing of the score sequence to the GameManagementService.
     */
    @Override
    public Game gameScore(String scoreSequence) {
        validateScoreSequence(scoreSequence);
        return gameManagementService.gameScore(scoreSequence);
    }


    private void validateScoreSequence(String scoreSequence) {
        if (StringUtils.isEmpty(scoreSequence)) {
            log.error("Score sequence is null or empty");
            throw new IllegalArgumentException(ExceptionMessage.NULL_EMPTY_SCORE_SEQUENCE);
        }
    }
}
