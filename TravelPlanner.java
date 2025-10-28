import java.util.*;
/*
 * Name: TravelPlanner.java
 * Purpose: This program defines classes to represent flights and itineraries. It calculates total travel time and total flight time for a given itinerary.
 * Programmer: Alex Kurcan
 * Date: 20/18/2025
 */


// Main class to manage travel planning
public class TravelPlanner {

    // Represents a single flight with flight number, departure, and arrival times
    static class Flight {
        private String flightNo; // Flight number identifier
        private GregorianCalendar departureTime; // Departure time of the flight
        private GregorianCalendar arrivalTime; // Arrival time of the flight

        // Constructor to initialize a flight with its number and times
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

        // Setter for departure time
        public void setDepartureTime(GregorianCalendar departureTime) {
            this.departureTime = departureTime;
        }

        // Getter for arrival time
        public GregorianCalendar getArrivalTime() {
            return arrivalTime;
        }

        // Setter for arrival time
        public void setArrivalTime(GregorianCalendar arrivalTime) {
            this.arrivalTime = arrivalTime;
        }

        // Calculates the flight duration in minutes
        public long getFlightTime() {
            long millis = arrivalTime.getTimeInMillis() - departureTime.getTimeInMillis();
            return millis / (60 * 1000); // Convert milliseconds to minutes
        }
    }

    // Represents an itinerary composed of multiple flights
    static class Itinerary {
        private List<Flight> flights; // List of flights in the itinerary

        // Constructor that initializes and sorts flights by departure time
        public Itinerary(List<Flight> flights) {
            this.flights = new ArrayList<>(flights); // Create a copy of the flight list
            this.flights.sort(Comparator.comparing(Flight::getDepartureTime)); // Sort flights chronologically
        }

        // Calculates total travel time from first departure to last arrival
        public long getTotalTravelTime() {
            if (flights.isEmpty()) return 0; // No flights means no travel time
            GregorianCalendar start = flights.get(0).getDepartureTime(); // First flight departure
            GregorianCalendar end = flights.get(flights.size() - 1).getArrivalTime(); // Last flight arrival
            return (end.getTimeInMillis() - start.getTimeInMillis()) / (60 * 1000); // Convert to minutes
        }

        // Calculates total time spent in the air across all flights
        public long getTotalFlightTime() {
            long total = 0;
            for (Flight flight : flights) {
                total += flight.getFlightTime(); // Sum each flight's duration
            }
            return total;
        }
    }

    // Main method to test the functionality of Flight and Itinerary classes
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
