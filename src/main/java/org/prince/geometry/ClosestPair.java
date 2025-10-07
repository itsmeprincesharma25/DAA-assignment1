package org.prince.geometry;

import java.util.*;

/*
 * This class finds the shortest distance between
 * any two points in a 2D plane.
 *
 * It uses the "Divide and Conquer" technique.
 *
 * Steps:
 * -------
 * 1. Sort all points based on their X-coordinate.
 * 2. Split the points into two halves (left and right).
 * 3. Recursively find the closest distance in each half.
 * 4. Then check the middle strip region for any closer pair.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */
public class ClosestPair {

    /*
     * This function is the main entry point.
     * It takes an array of Point objects as input
     * and returns the smallest distance found.
     */
    public static double findClosest(Point[] points) {

        // Step 1: Sort points based on x-coordinate
        Point[] sortedByX = points.clone();
        Arrays.sort(sortedByX, Comparator.comparingDouble(p -> p.x));

        // Temporary array used during merging
        Point[] aux = new Point[points.length];

        // Call the recursive helper function
        return closest(sortedByX, aux, 0, points.length - 1);
    }

    /*
     * Recursive function to find the closest pair distance.
     * It handles both halves and the middle strip.
     */
    private static double closest(Point[] pts, Point[] aux, int low, int high) {

        // Base Case: When the section has 3 or fewer points
        // then we can directly compute all pair distances
        if (high - low <= 3) {
            double minDistance = Double.POSITIVE_INFINITY;

            // Compare every pair of points in this small section
            for (int i = low; i <= high; i++) {
                for (int j = i + 1; j <= high; j++) {
                    double d = pts[i].distance(pts[j]);
                    if (d < minDistance) {
                        minDistance = d;
                    }
                }
            }

            // Sort this small part by y-coordinate for merging later
            Arrays.sort(pts, low, high + 1, Comparator.comparingDouble(p -> p.y));

            return minDistance;
        }

        // Step 1: Find the middle index
        int mid = (low + high) / 2;
        double midX = pts[mid].x;

        // Step 2: Recursively find the smallest distance in both halves
        double leftMin = closest(pts, aux, low, mid);
        double rightMin = closest(pts, aux, mid + 1, high);

        // Step 3: Get the smaller of the two distances
        double minDistance = Math.min(leftMin, rightMin);

        // Step 4: Merge both halves sorted by y-coordinate
        mergeByY(pts, aux, low, mid, high);

        // Step 5: Build the "strip" of points near the middle line
        int stripCount = 0;
        for (int i = low; i <= high; i++) {
            if (Math.abs(pts[i].x - midX) < minDistance) {
                aux[stripCount] = pts[i];
                stripCount++;
            }
        }

        // Step 6: Check points in the strip for closer pairs
        // A point in the strip needs to be compared with at most 7 others
        for (int i = 0; i < stripCount; i++) {
            for (int j = i + 1; j < stripCount &&
                    (aux[j].y - aux[i].y) < minDistance; j++) {
                double d = aux[i].distance(aux[j]);
                if (d < minDistance) {
                    minDistance = d;
                }
            }
        }

        // Step 7: Return the smallest distance found
        return minDistance;
    }

    /*
     * This function merges two sorted halves of the array
     * so that the entire section becomes sorted by y-coordinate.
     * It is similar to the merge step in Merge Sort.
     */
    private static void mergeByY(Point[] pts, Point[] aux, int low, int mid, int high) {
        int i = low;      // pointer for left half
        int j = mid + 1;  // pointer for right half
        int k = low;      // pointer for output array

        // Merge points based on their y-coordinates
        while (i <= mid && j <= high) {
            if (pts[i].y < pts[j].y) {
                aux[k] = pts[i];
                i++;
            } else {
                aux[k] = pts[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements from left half
        while (i <= mid) {
            aux[k] = pts[i];
            i++;
            k++;
        }

        // Copy remaining elements from right half
        while (j <= high) {
            aux[k] = pts[j];
            j++;
            k++;
        }

        // Copy merged data back to original array
        for (int t = low; t <= high; t++) {
            pts[t] = aux[t];
        }
    }
}
