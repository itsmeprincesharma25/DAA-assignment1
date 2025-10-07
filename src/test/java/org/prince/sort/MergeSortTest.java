package org.prince.sort;

import org.junit.jupiter.api.Test;
import org.prince.metrics.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/*
 * This test class checks if MergeSort works correctly.
 * It also shows how to measure time and metrics.
 */
public class MergeSortTest {

    @Test
    public void testMergeSortCorrectness() {
        // Create a random number generator
        Random random = new Random();

        // Run several test cases
        for (int test = 1; test <= 5; test++) {
            int size = 10;  // small size for testing
            int[] array = new int[size];

            // Fill the array with random numbers
            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(100);  // numbers between 0–99
            }

            // Make a copy of the array to compare later
            int[] expected = Arrays.copyOf(array, array.length);

            // Sort using Java's built-in sort (for correct answer)
            Arrays.sort(expected);

            // Sort using our MergeSort
            Metrics m = new Metrics();
            MergeSort.sort(array, m);

            // Check that both arrays are the same after sorting
            assertArrayEquals(expected, array);
        }
    }

    @Test
    public void testMergeSortPerformance() {
        // This test just prints the time and metrics for a larger array
        int size = 100;
        int[] array = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(1000);
        }

        Metrics m = new Metrics();
        long start = System.nanoTime();
        MergeSort.sort(array, m);
        long end = System.nanoTime();

        long elapsed = end - start;

        System.out.println("MergeSort completed!");
        System.out.println("Array size: " + size);
        System.out.println("Time (ns): " + elapsed);
        System.out.println("Comparisons: " + m.comparisons);
        System.out.println("Swaps: " + m.swaps);
        System.out.println("Max depth: " + m.maxDepth);
    }
}
