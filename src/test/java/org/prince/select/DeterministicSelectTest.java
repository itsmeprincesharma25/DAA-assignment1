package org.prince.select;

import org.junit.jupiter.api.Test;
import org.prince.metrics.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/*
 * This test checks if DeterministicSelect finds
 * the correct k-th smallest element.
 */
public class DeterministicSelectTest {

    @Test
    public void testKthSmallestElement() {
        Random random = new Random();

        for (int test = 1; test <= 5; test++) {
            int size = 10;
            int[] array = new int[size];

            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(100);
            }

            int[] sorted = Arrays.copyOf(array, array.length);
            Arrays.sort(sorted);

            int k = random.nextInt(size); // pick random index

            Metrics m = new Metrics();
            int result = DeterministicSelect.select(array, k, m);

            assertEquals(sorted[k], result);
        }
    }
}
