package edu.ucsd.maprouter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class MapRouterTest {
    /**
     * Test for calculateTravelTime method in MapRouter class.
     */
    @Test
    void testCalculateTravelTime() {

        double expectedResult = 12.5;

        MockMapsClient mockTime = new MockMapsClient(expectedResult);

        MapRouter router = new MapRouter(mockTime);

        double result = router.calculateTravelTime("UCSD", "Airport");

        assertEquals(expectedResult, result, "The travel time should be 12.5");
    }

    /**
     * Test for calculateTravelTime method in MapRouter class with different travel
     * times.
     */
    @Test
    void testDifferentTravelTime() {

        double expectedResult1 = 12.5;
        double expectedResult2 = 20;

        MockMapsClient client = new MockMapsClient(expectedResult1);

        MapRouter router = new MapRouter(client);

        double result = router.calculateTravelTime("UCSD", "Airport");
        assertEquals(expectedResult1, result, "The travel time should be 12.5");

        client.setMockedTime(expectedResult2);

        result = router.calculateTravelTime("UCSD", "Airport");
        assertEquals(expectedResult2, result, "The travel time should be 20");
    }
}
