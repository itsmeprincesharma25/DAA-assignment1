package org.prince.util;

import java.io.FileWriter;
import java.io.IOException;

/*
 * This class is a simple helper used to write data
 * into a CSV (Comma-Separated Values) file.
 *
 * Purpose:
 * --------
 * When we run algorithms such as MergeSort or QuickSort,
 * we collect performance data using the Metrics class
 * (like time, comparisons, and swaps).
 *
 * This CsvWriter class helps us to save those results
 * into a file so we can open it later in Excel or Google Sheets
 * to make graphs.
 */
public class CsvWriter {

    // The FileWriter object is used to write data into a file
    private FileWriter fileWriter;

    /*
     * Constructor:
     * ------------
     * This constructor creates (or opens) a file
     * at the given path for writing.
     *
     * If the file already exists, it will add new lines
     * at the end instead of deleting old data.
     */
    public CsvWriter(String filePath) throws IOException {
        // 'true' means "append mode" — it does not erase the file
        fileWriter = new FileWriter(filePath, true);
    }

    /*
     * This method writes one line of text to the CSV file.
     * Each line can contain comma-separated values.
     *
     * Example:
     * writer.writeLine("MergeSort,100,3000,10,150,20");
     */
    public void writeLine(String line) throws IOException {
        fileWriter.write(line + System.lineSeparator()); // Write the line and move to next line
        fileWriter.flush(); // Make sure data is saved to the file
    }

    /*
     * This method closes the FileWriter when we are done
     * writing all data. It is very important to call this
     * at the end to avoid losing data.
     */
    public void close() throws IOException {
        fileWriter.close(); // Release system resources
    }
}
