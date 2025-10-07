package org.prince.geometry;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * This test checks if the ClosestPair algorithm
 * correctly finds the smallest distance between points.
 */
public class ClosestPairTest {

    @Test
    public void testClosestPair() {
        // Create a few test points
        Point[] points = {
                new Point(2, 3),
                new Point(12, 30),
                new Point(40, 50),
                new Point(5, 1),
                new Point(12, 10),
                new Point(3, 4)
        };

        // Expected closest distance is between (2,3) and (3,4)
        double expected = Math.sqrt(2);  // ≈ 1.414

        double result = ClosestPair.findClosest(points);

        // Allow a small margin for floating point comparison
        assertEquals(expected, result, 0.001);
    }
}
