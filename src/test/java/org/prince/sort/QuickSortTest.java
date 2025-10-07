package org.prince.sort;

import org.junit.jupiter.api.Test;
import org.prince.metrics.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/*
 * This test class checks if QuickSort sorts correctly.
 */
public class QuickSortTest {

    @Test
    public void testQuickSortCorrectness() {
        Random random = new Random();

        for (int test = 1; test <= 5; test++) {
            int size = 10;
            int[] array = new int[size];

            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(100);
            }

            int[] expected = Arrays.copyOf(array, array.length);
            Arrays.sort(expected);

            Metrics m = new Metrics();
            QuickSort.sort(array, m);

            assertArrayEquals(expected, array);
        }
    }

    @Test
    public void testQuickSortPerformance() {
        int size = 100;
        int[] array = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(1000);
        }

        Metrics m = new Metrics();
        long start = System.nanoTime();
        QuickSort.sort(array, m);
        long end = System.nanoTime();

        System.out.println("QuickSort completed!");
        System.out.println("Array size: " + size);
        System.out.println("Time (ns): " + (end - start));
        System.out.println("Comparisons: " + m.comparisons);
        System.out.println("Swaps: " + m.swaps);
        System.out.println("Max depth: " + m.maxDepth);
    }
}
