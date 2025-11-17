package com.mycompany.flightplan;

import java.util.ArrayList;
import java.util.Stack;

/**
 * Finds all possible flight paths using ITERATIVE BACKTRACKING with a STACK.
 *
 *COLIN'S Explaintion:
 * Backtracking explores ALL possible paths in a graph by:
 *   1. Trying a path
 *   2. If it doesn't work, "backtrack" (undo) and try a different path
 *   3. Continue until all possibilities are explored
 *
 * WHY USE A STACK?
 *   - Stack naturally supports "backtracking" behavior
 *   - LIFO (Last In First Out) = explore deeply then backtrack
 *   - Avoids recursion (which can cause stack overflow for large graphs)
 *
 * ALGORITHM STEPS:
 *   1. Push origin city onto stack
 *   2. While stack not empty:
 *      a. Pop current path
 *      b. If reached destination, save path
 *      c. Otherwise, explore all adjacent cities
 *      d. For each unvisited adjacent city, create new path and push to stack
 *   3. Return all found paths
 *
 * Example trace for Dallas -> Houston:
 *
 *   Stack initially: [Dallas]
 *
 *   Pop: Dallas
 *   Adjacent cities: Austin, Chicago, Denver
 *   Push: [Dallas->Austin], [Dallas->Chicago], [Dallas->Denver]
 *
 *   Pop: Dallas->Denver (LIFO - last pushed, first popped)
 *   Not destination, explore neighbors...
 *
 *   Pop: Dallas->Chicago
 *   Not destination, explore neighbors...
 *
 *   Pop: Dallas->Austin
 *   Adjacent: Houston (not visited), Dallas (already visited - skip)
 *   Push: [Dallas->Austin->Houston]
 *
 *   Pop: Dallas->Austin->Houston
 *   FOUND DESTINATION! Save this path.
 *   Adjacent: Chicago, San Antonio, etc. Continue exploring...
 *
 * TIME COMPLEXITY: O(V + E) where V = cities, E = flights (for DFS traversal)
 *                  But finding ALL paths can be exponential in worst case
 *
 * @author enyuc
 */
public class PathFinder {
    private FlightGraph graph;

    /**
     * Constructs a PathFinder for the given flight graph.
     *
     * @param graph The flight graph to search
     */
    public PathFinder(FlightGraph graph) {
        this.graph = graph;
    }

    /**
     * Finds ALL possible paths from origin to destination using iterative backtracking.
     *
     * This method implements the CORE ALGORITHM of the assignment.
     *
     * @param origin The origin city name
     * @param destination The destination city name
     * @return ArrayList of all valid FlightPath objects
     */
    public ArrayList<FlightPath> findAllPaths(String origin, String destination) {
        ArrayList<FlightPath> allPaths = new ArrayList<>();

        // Validate that both cities exist in the graph
        if (!graph.hasCity(origin) || !graph.hasCity(destination)) {
            return allPaths; // Return empty list if cities don't exist
        }

        // THE STACK - this is the key data structure for backtracking!
        // Each element is a FlightPath representing a potential path being explored
        Stack<FlightPath> stack = new Stack<>();

        // STEP 1: Initialize with the origin city
        FlightPath initialPath = new FlightPath();
        initialPath.addCity(origin);
        stack.push(initialPath);

        // STEP 2: ITERATIVE BACKTRACKING LOOP
        // Continue until we've explored all possible paths
        while (!stack.isEmpty()) {
            // Pop the next path to explore
            // LIFO behavior: we explore deeply before backtracking
            FlightPath currentPath = stack.pop();
            String currentCity = currentPath.getLastCity();

            // STEP 3: Check if we've reached the destination
            if (currentCity.equals(destination)) {
                // Only save paths with more than one city (actual flights, not just origin)
                if (currentPath.size() > 1) {
                    allPaths.add(currentPath);
                }
                // Don't explore further from destination - this path is complete
                continue;
            }

            // STEP 4: Explore all adjacent cities (all outgoing flights)
            City city = graph.getCity(currentCity);
            if (city == null) continue;

            // Look at each flight from the current city
            for (Flight flight : city.getOutgoingFlights()) {
                String nextCity = flight.destination;

                // !!! Avoid cycles, NO INFINITES
                // Don't visit a city that's already in this path
                if (!currentPath.contains(nextCity)) {
                    // STEP 5: Create a NEW path extending the current path
                    // This is why we need the copy constructor!
                    // Each branch of exploration gets its own independent path
                    FlightPath newPath = new FlightPath(currentPath);
                    newPath.addCity(nextCity);
                    newPath.addCost(flight.cost);
                    newPath.addTime(flight.time);

                    // STEP 6: Push the new path onto the stack for exploration
                    // This path will be explored in a future iteration
                    stack.push(newPath);
                }
                // If city already visited in this path, skip it (prevents cycles)
            }
        }

        // STEP 7: Return all paths found
        return allPaths;
    }

    /**
     * Finds the top N paths sorted by the specified criteria.
     *
     * This method combines path finding, heap sort, and selection.
     *
     * @param origin The origin city
     * @param destination The destination city
     * @param sortByTime true = sort by time, false = sort by cost
     * @param topN The number of top paths to return (usually 3)
     * @return ArrayList of top N paths (or fewer if not enough paths exist)
     */
    public ArrayList<FlightPath> findTopPaths(String origin, String destination,
                                               boolean sortByTime, int topN) {
        // STEP 1: Find all possible paths
        ArrayList<FlightPath> allPaths = findAllPaths(origin, destination);

        if (allPaths.isEmpty()) {
            return allPaths; // No paths found
        }

        // STEP 2: Sort all paths using HEAP SORT
        HeapSort.sort(allPaths, sortByTime);

        // STEP 3: Return only the top N paths
        int count = Math.min(topN, allPaths.size());
        ArrayList<FlightPath> topPaths = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            topPaths.add(allPaths.get(i));
        }

        return topPaths;
    }
}
