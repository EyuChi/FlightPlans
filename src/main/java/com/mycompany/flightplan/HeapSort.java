package com.mycompany.flightplan;

import java.util.ArrayList;

/**
 * COLIN'S NOTES: 
 * HEAP SORT implementation for sorting flight paths.
 *
 * Heap Sort is an efficient sorting algorithm with:
 *   - Time Complexity: O(n log n) - always, even worst case
 *   - Space Complexity: O(1) - sorts in place
 *
 * How it works:
 *   1. Build a MAX HEAP from the array
 *   2. Repeatedly extract the maximum element and rebuild heap
 *   3. Result is a sorted array
 *
 * A heap is a binary tree where each parent is larger (max heap) or
 * smaller (min heap) than its children.
 *
 * Array representation of heap:
 *   Index:     0   1   2   3   4   5   6
 *   Value:   [50, 30, 20, 15, 10, 8, 16]
 *
 *   Tree structure:
 *   very nice.
 *           50
 *         /    \
 *       30      20
 *      / \     /  \
 *    15  10   8   16
 *
 *   For element at index i:
 *     - Left child:  2*i + 1
 *     - Right child: 2*i + 2
 *     - Parent:      (i-1)/2
 *
 * @author enyuc
 */
public class HeapSort {

    /**
     * Sorts an ArrayList of FlightPath objects using heap sort.
     *
     * @param paths The list of paths to sort
     * @param sortByTime true = sort by time, false = sort by cost
     */
    public static void sort(ArrayList<FlightPath> paths, boolean sortByTime) {
        int n = paths.size();

        // STEP 1: BUILD MAX HEAP
        // Start from the last non-leaf node and heapify each subtree
        // Last non-leaf node is at index (n/2 - 1)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(paths, n, i, sortByTime);
        }

        // STEP 2: EXTRACT ELEMENTS FROM HEAP ONE BY ONE
        // The root (index 0) is always the maximum in a max heap
        for (int i = n - 1; i > 0; i--) {
            // Move current root (maximum) to end of array
            swap(paths, 0, i);

            // Heapify the reduced heap (excluding sorted elements)
            // This restores the heap property for the remaining elements
            heapify(paths, i, 0, sortByTime);
        }
    }

    /**
     * Heapifies a subtree rooted at index i.
     *
     * This ensures the MAX HEAP property is maintained:
     * "Every parent node must be >= both its children"
     *
     * Process:
     *   1. Compare root with left and right children
     *   2. Find the largest of the three
     *   3. If largest is not root, swap and recursively heapify
     *
     * @param paths The list of paths
     * @param heapSize The size of the heap (elements to consider)
     * @param i The index of the root of the subtree
     * @param sortByTime true = compare by time, false = compare by cost
     */
    private static void heapify(ArrayList<FlightPath> paths, int heapSize, int i, boolean sortByTime) {
        int largest = i;           // Initialize largest as root
        int left = 2 * i + 1;      // Left child index
        int right = 2 * i + 2;     // Right child index

        // Check if left child exists AND is larger than root
        if (left < heapSize && compare(paths.get(left), paths.get(largest), sortByTime) > 0) {
            largest = left;
        }

        // Check if right child exists AND is larger than current largest
        if (right < heapSize && compare(paths.get(right), paths.get(largest), sortByTime) > 0) {
            largest = right;
        }

        // If largest is not root, we need to swap and continue heapifying
        if (largest != i) {
            swap(paths, i, largest);

            // Recursively heapify the affected subtree
            // This propagates the heap property down the tree
            heapify(paths, heapSize, largest, sortByTime);
        }
    }

    /**
     * Compares two FlightPath objects based on the sort criteria.
     *
     * @param path1 First path
     * @param path2 Second path
     * @param sortByTime true = compare by time, false = compare by cost
     * @return positive if path1 > path2, negative if path1 < path2, 0 if equal
     */
    private static int compare(FlightPath path1, FlightPath path2, boolean sortByTime) {
        if (sortByTime) {
            // Compare by time
            return Integer.compare(path1.getTotalTime(), path2.getTotalTime());
        } else {
            // Compare by cost
            return Integer.compare(path1.getTotalCost(), path2.getTotalCost());
        }
    }

    /**
     * Swaps two elements in the ArrayList.
     *
     * @param paths The list
     * @param i Index of first element
     * @param j Index of second element
     */
    private static void swap(ArrayList<FlightPath> paths, int i, int j) {
        FlightPath temp = paths.get(i);
        paths.set(i, paths.get(j));
        paths.set(j, temp);
    }
}
