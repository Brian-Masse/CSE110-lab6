package edu.ucsd.maprouter;

public class MockMapsClient implements IMapsClient {

    private double fixedTime; 

    public MockMapsClient(double fixedTime) {
        this.fixedTime = fixedTime;
    }

    public double getMinutesEstimate(String start, String end) {
        return this.fixedTime;
    }

    public void setMockedTime(double time) {
        this.fixedTime = time;
    }

}