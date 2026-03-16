package com.example.tennisscoringapi.domain;

import com.example.tennisscoringapi.domain.model.Point;
import com.example.tennisscoringapi.domain.service.ScoreManagementServiceImpl;
import com.example.tennisscoringapi.domain.service.port.ScoreManagementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tennis Score Management")
public class ScoreManagementServiceTest {

    private ScoreManagementService service;

    @BeforeEach
    public void setUp() {
        service = new ScoreManagementServiceImpl();
    }

    @Test
    @DisplayName("0 point → '0'")
    public void shouldConvertZeroPoints() {
        assertEquals("0", service.toTennisPoints(0, false));
    }

    @Test
    @DisplayName("1 point → '15'")
    public void shouldConvertOnePoint() {
        assertEquals("15", service.toTennisPoints(1, false));
    }

    @Test
    @DisplayName("2 points → '30'")
    public void shouldConvertTwoPoints() {
        assertEquals("30", service.toTennisPoints(2, false));
    }

    @Test
    @DisplayName("3 points → '40'")
    public void shouldConvertThreePoints() {
        assertEquals("40", service.toTennisPoints(3, false));
    }

    @Test
    @DisplayName("4+ points with advantage → 'A'")
    public void shouldConvertAdvantageToA() {
        assertEquals("A", service.toTennisPoints(4, true));
        assertEquals("A", service.toTennisPoints(5, true));
    }

    @Test
    @DisplayName("should create a score with normal points")
    public void shouldCreateScoreWithNormalPoints() {
        // When
        Point point = service.createPoint(1, 0, false, false);

        // Then
        assertEquals("15", point.getPlayerA());
        assertEquals("0", point.getPlayerB());
    }

    @Test
    @DisplayName("should create a score with advantage for A")
    public void shouldCreateScoreWithAdvantageA() {
        // When
        Point point = service.createPoint(4, 3, true, false);

        // Then
        assertEquals("A", point.getPlayerA());
        assertEquals("40", point.getPlayerB());
    }

    @Test
    @DisplayName("should create a score with advantage for B")
    public void shouldAcceptValidSequence() {
        assertDoesNotThrow(() -> service.validateSequence("ABABAA"));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for null sequence")
    public void shouldThrowWhenSequenceIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validateSequence(null));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for empty sequence")
    public void shouldThrowWhenSequenceIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validateSequence(""));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldThrowWhenSequenceContainsInvalidCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validateSequence("ABAC"));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldThrowWhenSequenceContainsNumbers() {
        assertThrows(IllegalArgumentException.class,
                () -> service.validateSequence("AB1AB"));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldWinWhen4PointsAnd2AheadForA() {
        assertTrue(service.isGameWon(4, 2));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldWinWhen4PointsAnd2AheadForB() {
        assertTrue(service.isGameWon(2, 4));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldWinWhen6PointsAnd2AheadForA() {
        assertTrue(service.isGameWon(6, 4));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldNotWinWhenEqual() {
        assertFalse(service.isGameWon(3, 3));
        assertFalse(service.isGameWon(4, 4));
    }

    @Test
    @DisplayName("should throw IllegalArgumentException for sequence with invalid characters")
    public void shouldNotWinWhenOnly1Ahead() {
        assertFalse(service.isGameWon(4, 3));
        assertFalse(service.isGameWon(3, 4));
    }


    @Test
    @DisplayName("should return A as winner when A has 4 points and 2 points ahead")
    public void shouldReturnAAsWinner() {
        assertEquals("A", service.getWinner(4, 2));
    }

    @Test
    @DisplayName("should return B as winner when B has 4 points and 2 points ahead")
    public void shouldReturnBAsWinner() {
        assertEquals("B", service.getWinner(2, 4));
    }

    @Test
    @DisplayName("should return A as winner when A has 6 points and 2 points ahead")
    public void shouldReturnNullWhenGameNotWon() {
        assertNull(service.getWinner(3, 3));
        assertNull(service.getWinner(4, 3));
    }

    @Test
    @DisplayName("should recognize deuce when both players have 3 points and the same number of points")
    public void shouldBeDeuceAt3_3() {
        assertTrue(service.isDeuce(3, 3));
    }

    @Test
    @DisplayName("should recognize deuce when both players have 4 points and the same number of points")
    public void shouldBeDeuceAt4_4() {
        assertTrue(service.isDeuce(4, 4));
    }

    @Test
    @DisplayName("should recognize deuce when both players have 5 points and the same number of points")
    public void shouldBeDeuceAt5_5() {
        assertTrue(service.isDeuce(5, 5));
    }

    @Test
    @DisplayName("should recognize that the game is not in deuce when one player has more points than the other")
    public void shouldNotBeDeuceWhenOneSideWins() {
        assertFalse(service.isDeuce(4, 2));
    }

    @Test
    @DisplayName("should recognize that the game is not in deuce when one player has more points than the other")
    public void shouldNotBeDeuceBeforeThreePoints() {
        assertFalse(service.isDeuce(2, 2));
    }


    @Test
    @DisplayName("should recognize that A has the advantage when A has 4 points and 1 point ahead")
    public void shouldHaveAdvantageAWhen4_3() {
        assertTrue(service.hasAdvantageA(4, 3));
    }

    @Test
    @DisplayName("should recognize that B has the advantage when B has 4 points and 1 point ahead")
    public void shouldHaveAdvantageBWhen3_4() {
        assertTrue(service.hasAdvantageB(3, 4));
    }

    @Test
    @DisplayName("should recognize that neither player has the advantage when both players have the same number of points")
    public void shouldNotHaveAdvantageWhenDeuce() {
        assertFalse(service.hasAdvantageA(4, 4));
        assertFalse(service.hasAdvantageB(4, 4));
    }

    @Test
    @DisplayName("should recognize that neither player has the advantage when one player is 2 points ahead")
    public void shouldNotHaveAdvantageWhen2Ahead() {
        assertFalse(service.hasAdvantageA(4, 2));
        assertFalse(service.hasAdvantageB(2, 4));
    }
}


