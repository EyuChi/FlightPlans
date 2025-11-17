package com.mycompany.flightplan;

import java.util.ArrayList;

/**
 * Represents a complete flight path from origin to destination.
 *
 * This class stores:
 *   1. The sequence of cities visited (e.g., Dallas -> Austin -> Houston)
 *   2. Running totals of cost and time
 *   3. Methods to check for cycles (visited cities)
 *
 * Used by the backtracking algorithm to build and track potential paths.
 *
 * Example:
 *   Path 1: ["Dallas", "Houston"]           - Cost: $101, Time: 51min
 *   Path 2: ["Dallas", "Austin", "Houston"] - Cost: $193, Time: 86min
 *
 * @author enyuc
 */
public class FlightPath {
    // The sequence of cities in this path
    private ArrayList<String> cities;

    // Running total of costs for all flights in this path
    private int totalCost;

    // Running total of time for all flights in this path
    private int totalTime;

    /**
     * Constructs an empty flight path.
     */
    public FlightPath() {
        this.cities = new ArrayList<>();
        this.totalCost = 0;
        this.totalTime = 0;
    }

    /**
     * COPY CONSTRUCTOR - Creates a new FlightPath by copying an existing one.
     *
     * This is CRITICAL for the backtracking algorithm!
     * When we explore multiple branches, we need to create separate copies
     * of the path so that each branch has its own independent path.
     *
     * @param other The FlightPath to copy
     */
    public FlightPath(FlightPath other) {
        // Create a new ArrayList with the same cities
        this.cities = new ArrayList<>(other.cities);
        this.totalCost = other.totalCost;
        this.totalTime = other.totalTime;
    }

    /**
     * Adds a city to the path.
     *
     * @param cityName The name of the city to add
     */
    public void addCity(String cityName) {
        cities.add(cityName);
    }

    /**
     * Adds to the running total cost.
     *
     * @param cost The cost to add
     */
    public void addCost(int cost) {
        this.totalCost += cost;
    }

    /**
     * Adds to the running total time.
     *
     * @param time The time to add (in minutes)
     */
    public void addTime(int time) {
        this.totalTime += time;
    }

    /**
     * Checks if a city is already in this path.
     *
     * KEY CONCEPT: This prevents CYCLES in the graph!
     * A cycle would be: Dallas -> Austin -> Houston -> Dallas (bad!)
     *
     * Before adding a city to the path, we check if it's already been visited.
     * This ensures each city appears at most once in a path.
     *
     * @param cityName The city to check
     * @return true if the city is already in the path, false otherwise
     */
    public boolean contains(String cityName) {
        return cities.contains(cityName);
    }

    /**
     * Gets the last city in the path.
     * Used by backtracking to know where we currently are.
     *
     * @return The last city name, or null if path is empty
     */
    public String getLastCity() {
        if (cities.isEmpty()) {
            return null;
        }
        return cities.get(cities.size() - 1);
    }

    /**
     * Gets the number of cities in the path.
     *
     * @return The path length (number of cities)
     */
    public int size() {
        return cities.size();
    }

    /**
     * Gets the total cost of this path.
     *
     * @return Total cost in dollars
     */
    public int getTotalCost() {
        return totalCost;
    }

    /**
     * Gets the total time of this path.
     *
     * @return Total time in minutes
     */
    public int getTotalTime() {
        return totalTime;
    }

    /**
     * Formats the path as a string with arrows.
     *
     * Example: "Dallas -> Austin -> Houston"
     *
     * @return Formatted path string
     */
    public String getPathString() {
        return String.join(" -> ", cities);
    }

    @Override
    public String toString() {
        return String.format("%s. Time: %d Cost: %.2f",
            getPathString(), totalTime, (double) totalCost);
    }
}
