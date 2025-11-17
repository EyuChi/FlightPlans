/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.flightplan;

import java.io.IOException;
import java.util.ArrayList;

/**
 * MAIN CLASS - FlightPlan
 *
 * This is the entry point and orchestrator for the flight planning system.
 *
 * PROGRAM FLOW:
 *   1. Read flight data from CSV (builds list of Flight objects)
 *   2. Build the adjacency list graph from flights
 *   3. Read requested flight plans from CSV
 *   4. For each request:
 *      a. Use PathFinder to find all paths (iterative backtracking)
 *      b. Sort paths using HeapSort (by time or cost)
 *   5. Select top 3 paths and print them out for each request
 *   
 *
 * Note: Minimal code in main()
 *       Most logic is delegated to specialized classes.
 *       So everything is beautiful and neat
 *       There are some fun comments in my classes so you have fun while reading
 *
 * @author enyuc
 */
public class FlightPlan {

    /**
     * Main entry point for the flight planning application.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            System.out.println("=== Flight Planner Starting ===");

            // STEP 1: Read all flight data from CSV
            System.out.println("\n1. Loading flight data.");
            readFlightData reader = new readFlightData();
            reader.readFlightData("flight_data.csv");
            ArrayList<Flight> allFlights = reader.allFlights;
            System.out.println("Loaded " + allFlights.size() + " flight connections");

            // STEP 2: Build the ADJACENCY LIST graph structure
            System.out.println("\n2. Building flight graph (adjacency list)");
            FlightGraph graph = new FlightGraph();
            for (Flight flight : allFlights) {
                graph.addFlight(flight);
            }
            System.out.println("Graph built with " + graph.getCityCount() + " cities");

            // THE FABLED Adajency List
            graph.printGraph();

            // STEP 3: Create PathFinder (uses stack-based backtracking)
            PathFinder pathFinder = new PathFinder(graph);

            // STEP 4: Read requested flight plans
            System.out.println("\n3. Loading flight requests");
            readRequestedFlights requestReader = new readRequestedFlights();
            requestReader.readRequestedFlights("requested_flights.csv");
            ArrayList<FlightRequest> requests = requestReader.requestedFlights;
            System.out.println("   ✓ Loaded " + requests.size() + " flight requests");

            // STEP 5: Process each flight request
            System.out.println("\n4. Finding optimal flight paths");
            ArrayList<OutputWriter.FlightResult> results = new ArrayList<>();

            for (FlightRequest request : requests) {
                // Determine sort preference
                boolean sortByTime = (request.sortBy == 'T' || request.sortBy == 't');

                // Find top 3 paths using backtracking + heap sort 
                ArrayList<FlightPath> topPaths = pathFinder.findTopPaths(
                    request.origin,
                    request.destination,
                    sortByTime,
                    3  // Top 3 paths
                );

                // Store result
                results.add(new OutputWriter.FlightResult(
                    request.origin,
                    request.destination,
                    sortByTime,
                    topPaths
                ));

                // Progress indicator
                System.out.println("   ✓ " + request.origin + " -> " + request.destination +
                                   " (" + topPaths.size() + " paths found)");
            }

    

            // STEP 6: Print results to console for easy viewing
            OutputWriter.printResults(results);

            System.out.println("Flight Planner Complete! Yippe!");

        } catch (Exception e) {
            System.err.println("ERROR: Unexpected error - " + e.getMessage());
            e.printStackTrace();
        }
    }
}
