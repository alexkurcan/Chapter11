/*
 * Name: TravelPlanner.java
 * Purpose: This program defines classes to represent flights and itineraries. It calculates total travel time and total flight time for a given itinerary.
 * Programmer: Alex Kurcan
 * Date: 20/18/2025
 */

import java.util.*;

// Main class to manage travel planning
public class TravelPlanner {

    // Represents a single flight
    static class Flight {
        String flightNo; // Flight number
        GregorianCalendar departureTime; // Departure time
        GregorianCalendar arrivalTime;   // Arrival time

        // Constructor to initialize a flight
        public Flight(String flightNo, GregorianCalendar departureTime, GregorianCalendar arrivalTime) {
            this.flightNo = flightNo;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
        }

        // Getter for flight number
        public String getFlightNo() {
            return flightNo;
        }

        // Getter for departure time
        public GregorianCalendar getDepartureTime() {
            return departureTime;
        }

        // Getter for arrival time
        public GregorianCalendar getArrivalTime() {
            return arrivalTime;
        }

        // Calculate the flight duration in minutes
        public long getFlightTime() {
            long start = departureTime.getTimeInMillis();
            long end = arrivalTime.getTimeInMillis();
            return (end - start) / (60 * 1000); // Convert milliseconds to minutes
        }
    }

    // Represents an itinerary with multiple flights
    static class Itinerary {
        List<Flight> flights;

        // Constructor to store flights (no advanced sorting)
        public Itinerary(List<Flight> flights) {
            this.flights = new ArrayList<>();
            for (Flight f : flights) {
                this.flights.add(f); // Add each flight
            }
        }

        // Total travel time from first departure to last arrival
        public long getTotalTravelTime() {
            if (flights.size() == 0) return 0;

            Flight first = flights.get(0);
            Flight last = flights.get(flights.size() - 1);

            long start = first.getDepartureTime().getTimeInMillis();
            long end = last.getArrivalTime().getTimeInMillis();

            return (end - start) / (60 * 1000); // Convert to minutes
        }

        // Total flight time (sum of all flight durations)
        public long getTotalFlightTime() {
            long total = 0;
            for (Flight f : flights) {
                total += f.getFlightTime();
            }
            return total;
        }
    }

    public static void main(String[] args) {
        List<Flight> flights = new ArrayList<>(); // Create a list to hold flights

        // Add sample flights with flight number, departure, and arrival times
        flights.add(new Flight("US230",
            new GregorianCalendar(2014, 4, 5, 5, 5, 0),
            new GregorianCalendar(2014, 4, 5, 6, 15, 0)));

        flights.add(new Flight("US235",
            new GregorianCalendar(2014, 4, 5, 6, 55, 0),
            new GregorianCalendar(2014, 4, 5, 7, 45, 0)));

        flights.add(new Flight("US237",
            new GregorianCalendar(2014, 4, 5, 9, 35, 0),
            new GregorianCalendar(2014, 4, 5, 12, 55, 0)));

        // Create an itinerary from the list of flights
        Itinerary itinerary = new Itinerary(flights);

        // Print total travel time (from first departure to last arrival)
        System.out.println(itinerary.getTotalTravelTime()); // Expected: 470 minutes

        // Print total flight time (sum of all flight durations)
        System.out.println(itinerary.getTotalFlightTime()); // Expected: 320 minutes
    }
}
