package com.example.tennisscoringapi.domain.service;

import com.example.tennisscoringapi.domain.constant.ExceptionMessage;
import com.example.tennisscoringapi.domain.model.Point;
import com.example.tennisscoringapi.domain.service.port.ScoreManagementService;

/**
 * Implementation of the ScoreManagementService interface for managing tennis scores.
 */
public class ScoreManagementServiceImpl implements ScoreManagementService {

    private static final String VALID_SEQUENCE_PATTERN = "[AB]+";

    @Override
    public String toTennisPoints(int points, boolean isAdvantage) {
        if (isAdvantage) {
            return "A";
        } else {
            switch (points) {
                case 0:
                    return "0";
                case 1:
                    return "15";
                case 2:
                    return "30";
                default:
                    return "40";
            }
        }
    }

    @Override
    public Point createPoint(int pointsA, int pointsB, boolean isAdvantageA, boolean isAdvantageB) {
        return new Point(
                toTennisPoints(pointsA, isAdvantageA),
                toTennisPoints(pointsB, isAdvantageB)
        );
    }

    @Override
    public boolean isGameWon(int pointsA, int pointsB) {
        return (pointsA >= 4 && pointsA - pointsB >= 2) ||
                (pointsB >= 4 && pointsB - pointsA >= 2);
    }

    @Override
    public String getWinner(int pointsA, int pointsB) {
        if (pointsA >= 4 && pointsA - pointsB >= 2) {
            return "A";
        } else if (pointsB >= 4 && pointsB - pointsA >= 2) {
            return "B";
        }
        return null;
    }

    @Override
    public boolean isDeuce(int pointsA, int pointsB) {
        return pointsA >= 3 && pointsB >= 3 && pointsA == pointsB;
    }

    @Override
    public boolean hasAdvantageA(int pointsA, int pointsB) {
        return pointsA >= 4 && pointsA - pointsB == 1;
    }

    @Override
    public boolean hasAdvantageB(int pointsA, int pointsB) {
        return pointsB >= 4 && pointsB - pointsA == 1;
    }

    @Override
    public void validateSequence(String sequence) {
        if (sequence == null || sequence.isEmpty() || !sequence.matches(VALID_SEQUENCE_PATTERN)) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_SCORE_SEQUENCE);
        }
    }
}

