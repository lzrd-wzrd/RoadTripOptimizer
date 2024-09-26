package com.tco.requests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.tco.misc.BadRequestException;
import com.tco.request.Distances;

public class TestDistanceRequest {

    private DistanceRequest distanceRequest;
    private Places places;
    private Place place1, place2;
    private final Double earthRadius = 6371.0;  

    @BeforeEach
    public void setUp() {
        distanceRequest = new DistanceRequest();
        places = new Places();
        place1 = new Place(40.7128, -74.0060); 
        place2 = new Place(34.0522, -118.2437); 
        places.add(place1);
        places.add(place2);
        distanceRequest.setEarthRadius(earthRadius);
    }

    @Test
    @DisplayName("buildResponse: Distances calculated correctly using vincenty formula")
    public void validPlacesAndVincentyFormula() throws BadRequestException {
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("vincenty");
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertTrue(distances.get(0) > 0);  
    }

    @Test
    @DisplayName("buildResponse: Defaults to vincenty formula when formula is null")
    public void nullFormulaDefaultsToVincenty() throws BadRequestException {
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula(null); 
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertTrue(distances.get(0) > 0);  
    }

    @Test
    @DisplayName("buildResponse: Handles case with one place")
    public void onePlace() throws BadRequestException {
        places.clear();
        places.add(place1);  
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("vincenty");
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertEquals(1, distances.size());  
        assertEquals(0L, distances.get(0)); 
    }

    @Test
    @DisplayName("buildResponse: Throws BadRequestException with invalid formula")
    public void invalidFormulaThrowsException() {
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("invalidFormula");

        assertThrows(BadRequestException.class, () -> {
            distanceRequest.buildResponse();
        });
    }

    @Test
    @DisplayName("buildResponse: Handles empty places")
    public void emptyPlaces() throws BadRequestException {
        distanceRequest.setPlaces(new Places());  
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertEquals(0, distances.size());  
    }
}
