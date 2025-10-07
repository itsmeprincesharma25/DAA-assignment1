# 🧮 DAA Assignment 1 – Divide and Conquer Algorithms

**Course:** Design and Analysis of Algorithms (DAA)  
**Student Name:** Prince Sharma  
**Project Name:** DAA-assignment1  
**Language:** Java  
**IDE:** IntelliJ IDEA Community Edition  
**Build Tool:** Maven

---

## 📘 Overview

This project implements and analyzes multiple **Divide and Conquer** algorithms in Java.  
Each algorithm is instrumented with a `Metrics` class to measure performance statistics such as:
- Execution Time (nanoseconds)
- Number of Comparisons
- Number of Swaps
- Maximum Recursion Depth

All results are saved in a CSV file (`results.csv`) using the `CsvWriter` class for easy graph plotting and comparison.

---

## ⚙️ Algorithms Implemented

| Algorithm | Package | Description |
|------------|----------|-------------|
| **Merge Sort** | `org.prince.sort` | Classic divide and conquer sorting algorithm with O(n log n) complexity. |
| **Quick Sort** | `org.prince.sort` | Uses random pivot selection and recursion to achieve average O(n log n). |
| **Deterministic Select (Median of Medians)** | `org.prince.select` | Finds the k-th smallest element in linear time O(n). |
| **Closest Pair of Points** | `org.prince.geometry` | Finds two points with the smallest distance using divide and conquer (O(n log n)). |
| **CsvWriter** | `org.prince.util` | Writes algorithm results into a CSV file. |
| **Metrics** | `org.prince.metrics` | Tracks time, comparisons, swaps, and recursion depth. |

---

## 📁 Project Structure

