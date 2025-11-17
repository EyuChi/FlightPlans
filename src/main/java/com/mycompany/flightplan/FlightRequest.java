
package com.mycompany.flightplan;

/**
 * This is a simple class object to hold what a request will have
 *  It will have:
 *      Origin, Destination, Time or Cost. 
 * 
 *  Not much else here though
 *  Come here often?
 * 
 * @author enyuc
 */
public class FlightRequest {
    String origin;
    String destination;
    char sortBy;
    
    public FlightRequest(String origin, String Destination, char sortBy) {
        this.origin = origin;
        this.destination = Destination;  // Fixed: was using lowercase 'destination' instead of parameter 'Destination'
        this.sortBy = sortBy;
    }
    
}