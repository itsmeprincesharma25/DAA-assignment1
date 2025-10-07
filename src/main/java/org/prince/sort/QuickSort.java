package org.prince.sort;

import org.prince.metrics.Metrics;
import java.util.Random;

/*
 * This class implements the Quick Sort algorithm.
 *
 * Quick Sort is also a "Divide and Conquer" algorithm.
 * It works in the following steps:
 *
 * 1. Choose a "pivot" element from the array.
 * 2. Partition the array into two parts:
 *    - Elements smaller than pivot
 *    - Elements larger than pivot
 * 3. Recursively apply Quick Sort to both parts.
 *
 * Average Time Complexity: O(n log n)
 * Worst Case Time Complexity: O(n^2)
 * Space Complexity: O(log n)
 */
public class QuickSort {

    // Random number generator to choose random pivots
    private static final Random random = new Random();

    // Cutoff value - for small arrays, use insertion sort
    private static final int CUTOFF = 16;

    /*
     * This is the main public function that will be called
     * to perform Quick Sort on an array.
     */
    public static void sort(int[] a, Metrics m) {
        // Check if array is null or has 1 element
        if (a == null || a.length <= 1) {
            return;
        }

        // Shuffle the array to avoid worst-case (already sorted) scenario
        shuffle(a);

        // Start the recursive sorting process
        quickSort(a, 0, a.length - 1, m);
    }

    /*
     * This is the recursive function that performs Quick Sort.
     * It uses "tail recursion" optimization — that means we
     * sort one side recursively and the other side in a loop.
     */
    private static void quickSort(int[] a, int low, int high, Metrics m) {

        // Continue until the low index becomes greater than high
        while (low < high) {

            // If subarray is very small, use insertion sort
            if (high - low + 1 <= CUTOFF) {
                insertionSort(a, low, high, m);
                break;
            }

            // Enter a new recursive level for depth tracking
            m.enter();

            // Choose a random pivot index between low and high
            int pivotIndex = low + random.nextInt(high - low + 1);

            // Get the pivot value
            int pivot = a[pivotIndex];

            // Partition the array and get the pivot's final index
            int partitionIndex = partition(a, low, high, pivot, m);

            // Exit the recursion level
            m.exit();

            // Decide which part to recurse on (smaller one first)
            if (partitionIndex - low < high - partitionIndex) {
                // Sort left side recursively
                quickSort(a, low, partitionIndex - 1, m);
                // Move to right side using loop (no new recursion)
                low = partitionIndex + 1;
            } else {
                // Sort right side recursively
                quickSort(a, partitionIndex + 1, high, m);
                // Move to left side using loop
                high = partitionIndex - 1;
            }
        }
    }

    /*
     * This function divides (partitions) the array around the pivot.
     * All elements smaller than pivot move to left,
     * and all elements greater than pivot move to right.
     *
     * It returns the final position (index) of the pivot.
     */
    private static int partition(int[] a, int low, int high, int pivot, Metrics m) {
        int i = low;   // Start from the beginning of the range
        int j = high;  // Start from the end of the range

        while (i <= j) {
            // Move i to the right until an element >= pivot is found
            while (i <= j && a[i] < pivot) {
                m.comparisons++;
                i++;
            }

            // Move j to the left until an element <= pivot is found
            while (i <= j && a[j] > pivot) {
                m.comparisons++;
                j--;
            }

            // Swap elements at i and j if they are on the wrong side
            if (i <= j) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                m.swaps++;

                // Move pointers inward
                i++;
                j--;
            }
        }

        // Return the final index of the pivot position
        return j;
    }

    /*
     * This function is a helper to perform simple insertion sort.
     * It is used when the array part is very small.
     */
    private static void insertionSort(int[] a, int low, int high, Metrics m) {
        for (int i = low + 1; i <= high; i++) {
            int key = a[i];
            int j = i - 1;

            // Move larger elements one position ahead
            while (j >= low && a[j] > key) {
                m.comparisons++;
                a[j + 1] = a[j];
                m.swaps++;
                j = j - 1;
            }

            a[j + 1] = key;
        }
    }

    /*
     * This function randomly shuffles the array to make sure
     * that the pivot selection does not always hit worst-case.
     */
    private static void shuffle(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int j = random.nextInt(i + 1); // Random index between 0 and i
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
    }
}
