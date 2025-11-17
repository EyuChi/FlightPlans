/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.flightplan;

/**
 *This is a simple class object to hold what a flight will have
 *  It will have:
 *      Origin, Destination, Time and Cost. 
 * 
 *  Heads up any data within the csv is AI generated,
 *  so your flights might contain the hallucinated values of GPT
 *  Yes of course Texas is right by Hawaii :D
 * 
 * @author enyuc
 */
public class Flight {
    String origin;
    String destination;
    int cost;
    int time;
    
    public Flight(String origin, String destination, int cost, int time) {
        this.origin = origin;
        this.destination = destination;
        this.cost = cost;
        this.time = time;
    }
}
