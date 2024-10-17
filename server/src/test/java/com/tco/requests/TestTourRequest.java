package com.tco.requests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.tco.misc.BadRequestException;

public class TestTourRequest {
    private TourRequest tourRequest;
    private Places places;
    private Place place1, place2;
    private final Double earthRadius = 6371.0;
    @BeforeEach
    public void setUp() {
        tourRequest = new TourRequest();
        places = new Places();
        place1 = new Place(40.7128, -74.0060); // New York
        place2 = new Place(34.0522, -118.2437); // Los Angeles
        places.add(place1);
        places.add(place2);
        tourRequest.setEarthRadius(earthRadius);
        tourRequest.setResponse(0.5); // Example response value
    }
    @Test
    @DisplayName("mckone52: Optimized tour is constructed correctly")
    public void validPlacesOptimizedTour() throws BadRequestException {
        tourRequest.setPlaces(places);
        tourRequest.setFormula("vincenty");
        tourRequest.buildResponse();

        Places optimizedPlaces = tourRequest.getPlaces();
        assertEquals(places.size(), optimizedPlaces.size());
        assertTrue(optimizedPlaces.get(0) != null);  // Check the first place is valid
    }

    @Test
    @DisplayName("mckone52: Handles case with one place")
    public void onePlace() throws BadRequestException {
        places.clear();
        places.add(place1);  // Only one place
        tourRequest.setPlaces(places);
        tourRequest.setFormula("vincenty");
        tourRequest.buildResponse();

        Places optimizedPlaces = tourRequest.getPlaces();
        assertEquals(1, optimizedPlaces.size());
    }
    @Test
    @DisplayName("mckone52: Handles multiple places correctly")
    public void multiplePlaces() throws BadRequestException {
        places.clear();
        places.add(new Place(40.7128, -74.0060));  // New York
        places.add(new Place(34.0522, -118.2437));  // Los Angeles
        places.add(new Place(51.5074, -0.1278));   // London
        tourRequest.setPlaces(places);
        tourRequest.setFormula("vincenty");
        tourRequest.buildResponse();

        Places optimizedPlaces = tourRequest.getPlaces();
        assertEquals(places.size(), optimizedPlaces.size());  // Check if all places are optimized
    }
    
}
