package com.mycompany.flightplan;

import java.util.LinkedList;

/**
 * 
 * @author enyuc
 */
public class City {
    private String name;

    // LinkedList of flights FROM this city TO other cities
    // This is the "adjacency list" for this specific node
    private LinkedList<Flight> outgoingFlights;

    /**
     * Constructs a new City node for the graph.
     * Simple stuff
     *
     * @param name The name of the city (e.g., "Dallas", "Austin")
     */
    public City(String name) {
        this.name = name;
        this.outgoingFlights = new LinkedList<>();
    }

    /**
     * Gets the city name.
     *
     * @return The city name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets all flights departing from this city.
     * This is how we traverse the graph - by following edges (flights).
     *
     * @return LinkedList of Flight objects
     */
    public LinkedList<Flight> getOutgoingFlights() {
        return outgoingFlights;
    }

    /**
     * Adds a flight edge from this city to a destination.
     * This builds the adjacency list structure.
     *
     * @param flight The flight to add to this city's adjacency list
     */
    public void addFlight(Flight flight) {
        outgoingFlights.add(flight);
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City city = (City) obj;
        return name.equals(city.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
