package com.tco.requests;

import java.util.*;
import java.lang.reflect.Method;
import java.lang.reflect.*;
import java.lang.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.tco.misc.BadRequestException;
import com.tco.request.Distances;
import com.tco.requests.DistanceRequest;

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
    @Test
    @DisplayName("mckone52: Distances calculated correctly using haversine formula")
    public void validPlacesAndHaversineFormula() throws BadRequestException {
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("haversine");
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertTrue(distances.get(0) > 0);  
    }

    @Test
    @DisplayName("mckone52: Distances calculated correctly using cosines formula")
    public void validPlacesAndCosinesFormula() throws BadRequestException {
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("cosines");
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertTrue(distances.get(0) > 0);  
    }
    @Test
    @DisplayName("mckone52: Handles multiple places correctly")
    public void multiplePlaces() throws BadRequestException {
        places.clear();
        places.add(new Place(40.7128, -74.0060));  
        places.add(new Place(34.0522, -118.2437));
        places.add(new Place(51.5074, -0.1278));   
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("vincenty");
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertEquals(places.size(), distances.size()); 
        assertTrue(distances.get(0) > 0);  
    }
    @Test
    @DisplayName("mckone52: Handles null places list")
    public void nullPlaces() throws BadRequestException {
        distanceRequest.setPlaces(null);  
        distanceRequest.buildResponse();

        Distances distances = distanceRequest.getDistances();
        assertEquals(0, distances.size());  
    }
    @Test 
    @DisplayName("c836890699: Tests if (placeObj instanceof Map) of convertToPlace()")
    public void instanceOfMap() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, BadRequestException {
        Map<String, Double> mapObject1 = new HashMap<>();
        mapObject1.put("latitude", -40.0);
        mapObject1.put("longitude", 100.0); 
        Place expectedPlace = new Place(-40.0, 100.0);

        DistanceRequest distRequest = new DistanceRequest();
        distRequest.setFormula("vincenty");
        distRequest.setEarthRadius(earthRadius);
        distRequest.buildResponse();

        Method method = DistanceRequest.class.getDeclaredMethod("convertToPlace", Object.class);
        method.setAccessible(true);
        Place convertedPlace = (Place) method.invoke(distRequest, mapObject1);
        assertEquals(convertedPlace, expectedPlace);
    }
    @Test 
    @DisplayName("c836890699: convertToPlace() returns null")
    public void returnsNull() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, BadRequestException {
        Distances distancesObj = new Distances();

        DistanceRequest distRequest = new DistanceRequest();
        distRequest.setFormula("vincenty");
        distRequest.setEarthRadius(earthRadius);
        distRequest.buildResponse();
        
        Method method = DistanceRequest.class.getDeclaredMethod("convertToPlace", Object.class);
        method.setAccessible(true);
        assertEquals(method.invoke(distRequest, distancesObj), null);
    }
    @Test 
    @DisplayName("c836890699: Testing setters and getters")
    public void settersAndGetters() throws BadRequestException {
        distanceRequest.setPlaces(places);
        distanceRequest.setFormula("vincenty");
        distanceRequest.buildResponse();

        assertEquals(distanceRequest.getPlaces(), places);
        assertEquals(distanceRequest.getEarthRadius(), earthRadius);
        assertEquals(distanceRequest.getFormula(), "vincenty");

        Distances d = new Distances();
        d.add(new Long(5));
        d.add(new Long(10));
        d.add(new Long(15));
        distanceRequest.setDistances(d);
        assertEquals(d, distanceRequest.getDistances());
    }
}
