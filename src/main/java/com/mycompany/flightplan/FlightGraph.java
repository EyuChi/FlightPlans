package com.mycompany.flightplan;

import java.util.HashMap;
import java.util.ArrayList;

/**
 * 
 * Colin's take on ADJACENCY LIST:
 *
 * Physical Structure:
 *   - Uses a HashMap to map city names to City objects
 *   - Each City object contains a LinkedList of flights (edges)
 *
 * Example visualization:
 *   HashMap<String, City>
 *   "Dallas"  -> City("Dallas") -> [Flight to Austin, Flight to Houston, ...]
 *   "Austin"  -> City("Austin") -> [Flight to Dallas, Flight to Houston, ...]
 * Space Complexity: O(V + E) where V = cities, E = flights
 *
 * @author enyuc
 */
public class FlightGraph {
    // HashMap provides O(1) lookup time to find a city by name
    // Key: City name (String), Value: City object with its adjacency list
    private HashMap<String, City> cities;

    /**
     * Constructs an empty flight graph.
     */
    public FlightGraph() {
        this.cities = new HashMap<>();
    }

    /**
     * Adds a BIDIRECTIONAL flight between two cities.
     *
     * Since flights work both ways (you can fly Dallas->Austin AND Austin->Dallas),
     * we add the flight edge in both directions.
     *
     * @param flight The flight containing origin, destination, cost, and time
     */
    public void addFlight(Flight flight) {
        String origin = flight.origin;
        String destination = flight.destination;

        // Ensure both cities exist in the graph
        // If a city doesn't exist yet, create it
        if (!cities.containsKey(origin)) {
            cities.put(origin, new City(origin));
        }
        if (!cities.containsKey(destination)) {
            cities.put(destination, new City(destination));
        }

        // Add forward edge: origin -> destination
        // This adds the flight to the origin city's adjacency list
        cities.get(origin).addFlight(flight);

        // Add reverse edge: destination -> origin (bidirectional)
        // Create a reverse flight with same cost and time
        Flight reverseFlight = new Flight(destination, origin, flight.cost, flight.time);
        cities.get(destination).addFlight(reverseFlight);
    }

    /**
     * Gets a city from the graph by name.
     *
     * Time Complexity: O(1) - HashMap lookup
     *
     * @param cityName The name of the city
     * @return The City object, or null if not found
     */
    public City getCity(String cityName) {
        return cities.get(cityName);
    }

    /**
     * Checks if a city exists in the graph.
     *
     * @param cityName The name of the city
     * @return true if the city exists, false otherwise
     */
    public boolean hasCity(String cityName) {
        return cities.containsKey(cityName);
    }

    /**
     * Gets all cities in the graph.
     *
     * @return Collection of all City objects
     */
    public Iterable<City> getAllCities() {
        return cities.values();
    }

    /**
     * Gets the number of cities (nodes) in the graph.
     *
     * @return Number of cities
     */
    public int getCityCount() {
        return cities.size();
    }

    /**
     * DEBUG method: Prints the entire adjacency list structure.
     */
    public void printGraph() {
        System.out.println("=== Flight Graph (Adjacency List) ===");
        for (City city : cities.values()) {
            System.out.print(city.getName() + " -> ");
            for (Flight f : city.getOutgoingFlights()) {
                System.out.print(f.destination + " ($" + f.cost + ", " + f.time + "min), ");
            }
            System.out.println();
        }
        System.out.println("=====================================");
    }
}
