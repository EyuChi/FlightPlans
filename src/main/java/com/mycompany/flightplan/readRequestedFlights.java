/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.flightplan;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author enyuc
 */
public class readRequestedFlights {
    static ArrayList<FlightRequest> requestedFlights = new ArrayList<>();
    
    public static void readRequestedFlights(String filename) {
    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
        // Skip the header line
        br.readLine();
        
        // Read each requested flight
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            
            if (parts.length == 3) {
                String origin = parts[0].trim();
                String destination = parts[1].trim();
                char sortBy = parts[2].trim().charAt(0); // 'T' or 'C' TIME OR COST
                
                // STORE the request in the ArrayList!
                FlightRequest request = new FlightRequest(origin, destination, sortBy);
                requestedFlights.add(request);
                
            }
        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
