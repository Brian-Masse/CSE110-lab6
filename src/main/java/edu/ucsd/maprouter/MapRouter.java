package edu.ucsd.maprouter;

public class MapRouter {    

    private IMapsClient client; 

    public MapRouter(IMapsClient client) {
        this.client = client;
    }

    /**
     * Calculates travel time between two points.
     */
    public double calculateTravelTime(String start, String end) {
        double time = client.getMinutesEstimate(start, end);

        System.out.println("Route found: " + time + " minutes.");
        return time;
    }
}