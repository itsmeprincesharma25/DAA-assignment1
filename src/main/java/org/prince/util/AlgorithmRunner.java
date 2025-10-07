package org.prince.util;

import org.prince.metrics.Metrics;
import org.prince.sort.MergeSort;
import org.prince.sort.QuickSort;
import org.prince.select.DeterministicSelect;
import org.prince.geometry.Point;
import org.prince.geometry.ClosestPair;

import java.util.Random;
import java.io.IOException;

/*
 * AlgorithmRunner.java
 * --------------------
 * This class runs all algorithms one by one and records their
 * performance results into a CSV file named "results.csv".
 *
 * The CSV file can be opened in Excel or Google Sheets to
 * make graphs for your report.
 *
 * Each line in the CSV will contain:
 * Algorithm, ArraySize, Time(ns), Comparisons, Swaps, MaxDepth
 */
public class AlgorithmRunner {

    public static void main(String[] args) {
        try {
            // Create a writer to save results into a CSV file
            CsvWriter writer = new CsvWriter("results.csv");

            // Write header line for CSV file
            writer.writeLine("Algorithm,ArraySize,Time(ns),Comparisons,Swaps,MaxDepth");

            // Run each algorithm
            runMergeSort(writer);
            runQuickSort(writer);
            runDeterministicSelect(writer);
            runClosestPair(writer);

            // Close the CSV file
            writer.close();

            System.out.println("\n✅ All results saved in results.csv");

        } catch (IOException e) {
            System.out.println("Error writing CSV file: " + e.getMessage());
        }
    }

    /*
     * Run MergeSort algorithm and record its performance.
     */
    private static void runMergeSort(CsvWriter writer) throws IOException {
        int size = 100;
        int[] arr = generateRandomArray(size);
        Metrics m = new Metrics();

        long start = System.nanoTime();
        MergeSort.sort(arr, m);
        long end = System.nanoTime();

        long time = end - start;

        writer.writeLine("MergeSort," + size + "," + time + "," +
                m.comparisons + "," + m.swaps + "," + m.maxDepth);

        System.out.println("MergeSort done: " + time + " ns");
    }

    /*
     * Run QuickSort algorithm and record its performance.
     */
    private static void runQuickSort(CsvWriter writer) throws IOException {
        int size = 100;
        int[] arr = generateRandomArray(size);
        Metrics m = new Metrics();

        long start = System.nanoTime();
        QuickSort.sort(arr, m);
        long end = System.nanoTime();

        long time = end - start;

        writer.writeLine("QuickSort," + size + "," + time + "," +
                m.comparisons + "," + m.swaps + "," + m.maxDepth);

        System.out.println("QuickSort done: " + time + " ns");
    }

    /*
     * Run DeterministicSelect algorithm and record its performance.
     */
    private static void runDeterministicSelect(CsvWriter writer) throws IOException {
        int size = 100;
        int[] arr = generateRandomArray(size);
        Metrics m = new Metrics();

        // We will find the median (middle element)
        int k = size / 2;

        long start = System.nanoTime();
        int result = DeterministicSelect.select(arr, k, m);
        long end = System.nanoTime();

        long time = end - start;

        writer.writeLine("DeterministicSelect," + size + "," + time + "," +
                m.comparisons + "," + m.swaps + "," + m.maxDepth);

        System.out.println("DeterministicSelect done: " + time + " ns");
        System.out.println("Median element = " + result);
    }

    /*
     * Run ClosestPair algorithm and record its performance.
     */
    private static void runClosestPair(CsvWriter writer) throws IOException {
        int size = 50;
        Point[] points = new Point[size];
        Random random = new Random();

        // Generate random points with x, y between 0–100
        for (int i = 0; i < size; i++) {
            double x = random.nextDouble() * 100;
            double y = random.nextDouble() * 100;
            points[i] = new Point(x, y);
        }

        long start = System.nanoTime();
        double minDist = ClosestPair.findClosest(points);
        long end = System.nanoTime();

        long time = end - start;

        // ClosestPair doesn’t use comparisons/swaps like sorting
        writer.writeLine("ClosestPair," + size + "," + time + ",0,0,0");

        System.out.println("ClosestPair done: " + time + " ns");
        System.out.println("Smallest distance found = " + minDist);
    }

    /*
     * Utility function to create a random integer array.
     */
    private static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(1000); // numbers between 0–999
        }

        return arr;
    }
}
