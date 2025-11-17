package com.mycompany.flightplan;

import java.util.ArrayList;

public class OutputWriter {

    /**
     * Prints all flight results to the console (System.out).
     *
     * @param results ArrayList of FlightResult objects
     */
    public static void printResults(ArrayList<FlightResult> results) {
        System.out.println("\n========================================");
        System.out.println("         FLIGHT PLAN RESULTS");
        System.out.println("========================================\n");

        // Process each flight request
        for (int i = 0; i < results.size(); i++) {
            FlightResult result = results.get(i);

            // Print flight header
            System.out.printf("Flight %d: %s, %s (%s)%n",
                i + 1,
                result.origin,
                result.destination,
                result.sortByTime ? "Time" : "Cost");

            // Check if any paths were found
            if (result.paths.isEmpty()) {
                System.out.println("Error: No flight path exists between these cities.");
            } else {
                // Print each path
                for (int j = 0; j < result.paths.size(); j++) {
                    FlightPath path = result.paths.get(j);
                    System.out.printf("Path %d: %s. Time: %d Cost: %.2f%n",
                        j + 1,
                        path.getPathString(),
                        path.getTotalTime(),
                        (double) path.getTotalCost());
                }
            }

            // Add blank line between flights
            if (i < results.size() - 1) {
                System.out.println();
            }
        }

        System.out.println("\n========================================\n");
    }

    /**
     * Inner class to hold the results for one flight request.
     *
     * This groups together all the information needed to output one flight:
     *   - Origin and destination cities
     *   - Sort preference (time or cost)
     *   - List of top paths found
     */
    public static class FlightResult {
        String origin;
        String destination;
        boolean sortByTime;
        ArrayList<FlightPath> paths;

        /**
         * Constructs a FlightResult.
         *
         * @param origin Origin city
         * @param destination Destination city
         * @param sortByTime true if sorted by time, false if by cost
         * @param paths The top paths found (max 3)
         */
        public FlightResult(String origin, String destination, boolean sortByTime, ArrayList<FlightPath> paths) {
            this.origin = origin;
            this.destination = destination;
            this.sortByTime = sortByTime;
            this.paths = paths;
        }
    }
}
