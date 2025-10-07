package org.prince.sort;

import org.prince.metrics.Metrics;

/*
 * This class implements the Merge Sort algorithm.
 * Merge Sort is a "Divide and Conquer" algorithm.
 *
 * Steps of Merge Sort:
 * 1. Divide the array into two halves.
 * 2. Recursively sort both halves.
 * 3. Merge the two sorted halves into one sorted array.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */
public class MergeSort {

    // This constant is used to switch to Insertion Sort
    // when the array size becomes very small.
    private static final int CUTOFF = 32;

    /*
     * Public method to sort the array.
     * It creates a temporary array (auxiliary array)
     * that is used during the merging process.
     */
    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) {
            return;  // No need to sort if array is empty or has 1 element
        }

        // Create an auxiliary array for merging
        int[] aux = new int[a.length];

        // Call the recursive function
        sort(a, aux, 0, a.length - 1, m);
    }

    /*
     * Recursive Merge Sort function.
     * It divides the array into halves and sorts them.
     */
    private static void sort(int[] a, int[] aux, int low, int high, Metrics m) {

        // If the range is small, use Insertion Sort instead
        if (high - low + 1 <= CUTOFF) {
            insertionSort(a, low, high, m);
            return;
        }

        // Enter a new recursive level
        m.enter();

        // Find the middle index
        int mid = (low + high) / 2;

        // Recursively sort the left half
        sort(a, aux, low, mid, m);

        // Recursively sort the right half
        sort(a, aux, mid + 1, high, m);

        // Merge the two sorted halves
        merge(a, aux, low, mid, high, m);

        // Exit the current recursion level
        m.exit();
    }

    /*
     * This function merges two sorted halves of the array.
     * The halves are:
     * Left part:  low → mid
     * Right part: mid+1 → high
     */
    private static void merge(int[] a, int[] aux, int low, int mid, int high, Metrics m) {

        // Copy the range to the auxiliary array
        for (int i = low; i <= high; i++) {
            aux[i] = a[i];
        }

        int left = low;      // Starting index of left half
        int right = mid + 1; // Starting index of right half
        int current = low;   // Current index in main array

        // Compare and merge elements
        while (left <= mid && right <= high) {
            m.comparisons = m.comparisons + 1; // Count comparison

            if (aux[left] <= aux[right]) {
                a[current] = aux[left];
                left = left + 1;
            } else {
                a[current] = aux[right];
                right = right + 1;
            }

            current = current + 1;
        }

        // Copy remaining elements from left half
        while (left <= mid) {
            a[current] = aux[left];
            current = current + 1;
            left = left + 1;
        }

        // Copy remaining elements from right half
        while (right <= high) {
            a[current] = aux[right];
            current = current + 1;
            right = right + 1;
        }
    }

    /*
     * This is a simple Insertion Sort.
     * It is used when the subarray size is very small.
     */
    private static void insertionSort(int[] a, int low, int high, Metrics m) {

        for (int i = low + 1; i <= high; i++) {
            int key = a[i];   // The current element to insert
            int j = i - 1;

            // Move larger elements one position ahead
            while (j >= low && a[j] > key) {
                m.comparisons = m.comparisons + 1;
                a[j + 1] = a[j];  // Shift element right
                m.swaps = m.swaps + 1;
                j = j - 1;
            }

            // Place the key in its correct position
            a[j + 1] = key;
        }
    }
}
