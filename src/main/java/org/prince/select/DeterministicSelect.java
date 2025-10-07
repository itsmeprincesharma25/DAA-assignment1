package org.prince.select;

import org.prince.metrics.Metrics;
import java.util.Arrays;

/*
 * Deterministic Select Algorithm (Median of Medians)
 * ---------------------------------------------------
 * Finds the k-th smallest element in O(n) worst-case time.
 * Works correctly for all cases, including duplicates.
 */
public class DeterministicSelect {

    private static final int GROUP_SIZE = 5;

    /*
     * Public method: find the k-th smallest element (0-based index)
     */
    public static int select(int[] array, int k, Metrics m) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        }
        if (k < 0 || k >= array.length) {
            throw new IllegalArgumentException("k out of range.");
        }

        return select(array, 0, array.length - 1, k, m);
    }

    /*
     * Recursive function implementing Median of Medians.
     */
    private static int select(int[] array, int low, int high, int k, Metrics m) {
        // Base case: small array, sort and return
        if (low == high) {
            return array[low];
        }

        // Step 1: Choose a good pivot using median of medians
        int pivot = medianOfMedians(array, low, high, m);

        // Step 2: Partition array around pivot
        int[] partition = partition(array, low, high, pivot, m);
        int leftEnd = partition[0];  // last index of left section
        int rightStart = partition[1]; // first index of right section

        // Step 3: Decide which section to recurse into
        if (k >= low && k <= leftEnd) {
            return select(array, low, leftEnd, k, m); // left side
        } else if (k >= rightStart && k <= high) {
            return select(array, rightStart, high, k, m); // right side
        } else {
            return pivot; // pivot is the k-th smallest
        }
    }

    /*
     * Partition with three sections:
     * [ < pivot | == pivot | > pivot ]
     * Returns two indices: end of left section and start of right section.
     */
    private static int[] partition(int[] array, int low, int high, int pivot, Metrics m) {
        int i = low, lt = low, gt = high;

        while (i <= gt) {
            m.comparisons++;
            if (array[i] < pivot) {
                swap(array, i, lt);
                lt++;
                i++;
                m.swaps++;
            } else if (array[i] > pivot) {
                swap(array, i, gt);
                gt--;
                m.swaps++;
            } else {
                i++;
            }
        }

        return new int[]{lt - 1, gt + 1};
    }

    /*
     * Median of Medians: finds a good pivot in linear time.
     */
    private static int medianOfMedians(int[] array, int low, int high, Metrics m) {
        int n = high - low + 1;
        if (n <= GROUP_SIZE) {
            Arrays.sort(array, low, high + 1);
            return array[low + n / 2];
        }

        int numGroups = (int) Math.ceil((double) n / GROUP_SIZE);
        int[] medians = new int[numGroups];

        for (int i = 0; i < numGroups; i++) {
            int start = low + i * GROUP_SIZE;
            int end = Math.min(start + GROUP_SIZE - 1, high);
            Arrays.sort(array, start, end + 1);
            medians[i] = array[start + (end - start) / 2];
        }

        return medianOfMedians(medians, 0, medians.length - 1, m);
    }

    /*
     * Swap helper function
     */
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
