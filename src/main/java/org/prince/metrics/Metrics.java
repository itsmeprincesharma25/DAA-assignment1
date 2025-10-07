package org.prince.metrics;

/*
 * This class is used to record and keep track of different
 * performance metrics for algorithms such as Merge Sort,
 * Quick Sort, etc.
 *
 * It keeps count of:
 * 1. Number of comparisons
 * 2. Number of swaps
 * 3. Maximum recursion depth reached
 */
public class Metrics {

    // Total number of comparisons made by the algorithm
    public long comparisons = 0;

    // Total number of swaps (data movements)
    public long swaps = 0;

    // To keep track of current recursion depth
    private int depth = 0;

    // To record the maximum recursion depth reached
    public int maxDepth = 0;

    /*
     * This method is called each time the algorithm
     * enters a new recursive call.
     */
    public void enter() {
        depth = depth + 1;  // Increase current depth by 1
        if (depth > maxDepth) {
            maxDepth = depth; // Update maximum depth if needed
        }
    }

    /*
     * This method is called each time the algorithm
     * exits a recursive call.
     */
    public void exit() {
        if (depth > 0) {
            depth = depth - 1;  // Decrease current depth
        }
    }

    /*
     * This method is used to format the collected metrics
     * as a single line of text that can be saved to a CSV file.
     * The line contains:
     * Algorithm name, input size, time taken, max depth, comparisons, swaps
     */
    public String toCsvLine(String algorithm, int n, long elapsedNanos) {
        return String.format(
                "%s,%d,%d,%d,%d,%d",
                algorithm,   // Algorithm name
                n,           // Input size
                elapsedNanos,// Time taken in nanoseconds
                maxDepth,    // Maximum recursion depth
                comparisons, // Number of comparisons
                swaps        // Number of swaps
        );
    }
}
