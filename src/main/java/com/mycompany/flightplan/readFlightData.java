
package com.mycompany.flightplan;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author enyuc
 */
public class readFlightData {
    static ArrayList<Flight> allFlights = new ArrayList<>();
    
    public static void readFlightData(String filename) {
    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
        // Skip the header line
        br.readLine();
        
        // Read each flight record
        String line;
        while ((line = br.readLine()) != null) {
            // Split by comma delimiter
            String[] parts = line.split(",");
            
            if (parts.length == 4) {
                // THESE HERE - variables ARE being set:
                String origin = parts[0].trim();
                String destination = parts[1].trim();
                int cost = Integer.parseInt(parts[2].trim());
                int time = Integer.parseInt(parts[3].trim());
                
               // Now you can USE them here!
                Flight flight = new Flight(origin, destination, cost, time);
                    allFlights.add(flight);
            }
        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    } catch (NumberFormatException e) {
        System.err.println("Error parsing number: " + e.getMessage());
        }
    }
}

