package com.example.tennisscoringapi.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PointTest {


    @Test
    @DisplayName("should create point with correct tennis scores")
    void shouldCreatePointWithCorrectTennisScores() {
        Point point = new Point();
        Point createdPoint = point.createPoint(3, 2, false, false);

        assertEquals("40", createdPoint.getPlayerA());
        assertEquals("30", createdPoint.getPlayerB());
    }

    @Test
    @DisplayName("should create point with advantage for player A")
    void shouldCreatePointWithAdvantageA() {
        Point point = new Point();
        Point createdPoint = point.createPoint(4, 3, true, false);

        assertEquals("A", createdPoint.getPlayerA());
        assertEquals("40", createdPoint.getPlayerB());
    }

    @Test
    @DisplayName("should create point with advantage for player B")
    void shouldCreatePointWithAdvantageB() {
        Point point = new Point();
        Point createdPoint = point.createPoint(3, 4, false, true);

        assertEquals("40", createdPoint.getPlayerA());
        assertEquals("A", createdPoint.getPlayerB());
    }
}
