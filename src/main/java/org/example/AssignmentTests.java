package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the constructor and average calculation
 */

public class AssignmentTests {

    /**
     * Tests that the constructor initializes the assignment and generates unique IDs.
     */

    @Test
    public void testConstructor() {
        Assignment a1 = new Assignment("Midterm", 25.0);
        Assignment a2 = new Assignment("Quiz", 10.0);

        assertEquals("Midterm", a1.getAssignmentName());
        assertEquals(25.0, a1.getWeight());
        assertTrue(a1.getScores().isEmpty());
        assertTrue(a1.getAssignmentId().startsWith("A"));
        assertNotEquals(a1.getAssignmentId(), a2.getAssignmentId());
    }

    /**
     * Tests that the average of multiple scores is correctly calculated
     */
    @Test
    public void testNormalAverage() {
        Assignment a = new Assignment("Quiz", 10.0);

        a.getScores().add(80);
        a.getScores().add(91);

        assertEquals(85.5, a.calcAssignmentAvg(), 0.001);
    }

    /**
     * Tests that an empty score list returns an average of zero.
     */

    @Test
    public void testEmptyAverage() {
        Assignment a = new Assignment("Quiz", 10.0);
        assertEquals(0.0, a.calcAssignmentAvg(), 0.001);
    }

    /**
     * Tests that null scores are ignored when calculating an average.
     */

    @Test
    public void testAverageWithNullScores() {
        Assignment a = new Assignment("Quiz", 10.0);

        a.getScores().add(80);
        a.getScores().add(null);
        a.getScores().add(100);

        assertEquals(90.0, a.calcAssignmentAvg(), 0.001);
    }

    /**
     * Tests that a list containing only null scores returns an average of zero.
     */

    @Test
    public void testAllNullScores() {
        Assignment a = new Assignment("Quiz", 10.0);

        a.getScores().add(null);
        a.getScores().add(null);

        assertEquals(0.0, a.calcAssignmentAvg(), 0.001);
    }
}