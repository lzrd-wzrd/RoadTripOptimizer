package com.tco.requests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

import com.tco.misc.BadRequestException;

public class TestNearRequest {

    private NearRequest nearRequest;

    @BeforeEach
    public void setUp() {
        nearRequest = new NearRequest();
    }

    @Test
    @DisplayName("kjoshi01-buildResponse: Valid input returns places and distances")
    public void testBuildResponseWithValidInput() throws Exception {
        Map<String, Object> place = new HashMap<>();
        place.put("latitude", 40.5762);
        place.put("longitude", -105.0808);
        place.put("name", "Test Location");

        nearRequest.setPlace(place);
        nearRequest.setDistance(10);
        nearRequest.setEarthRadius(3959.0); 
        nearRequest.setFormula("vincenty");
        nearRequest.setLimit(5);

        nearRequest.buildResponse();
        assertNotNull(nearRequest.getPlaces(), "Places should not be null for valid input.");
        assertNotNull(nearRequest.getDistances(), "Distances should not be null for valid input.");
        assertEquals(5, nearRequest.getPlaces().size(), "Number of places should match the limit.");
        assertEquals(5, nearRequest.getDistances().size(), "Number of distances should match the limit.");
    }

    @Test
    @DisplayName("mallpass: Null map should return null")
    public void testConvertMapToPlaceWithNullMap() {
        assertNull(nearRequest.convertMapToPlace(null));
    }

    @Test
    @DisplayName("mallpass: Missing latitude or longitude should return null")
    public void testConvertMapToPlaceWithMissingCoordinates() {
        Map<String, Object> map = new HashMap<>();
        map.put("latitude", 40.5762);

        assertNull(nearRequest.convertMapToPlace(map));

        map.remove("latitude");
        map.put("longitude", -105.0808);

        assertNull(nearRequest.convertMapToPlace(map));
    }

    @Test
    @DisplayName("mallpass: Valid map returns Place")
    public void testConvertMapToPlaceWithValidInput() {
        Map<String, Object> map = new HashMap<>();
        map.put("latitude", 40.5762);
        map.put("longitude", -105.0808);
        map.put("name", "Test Location");

        Place place = nearRequest.convertMapToPlace(map);

        assertNotNull(place);
        assertEquals("40.5762", place.get("latitude"));
        assertEquals("-105.0808", place.get("longitude"));
        assertEquals("Test Location", place.get("name"));
    }

    @Test
    @DisplayName("mallpass: Invalid latitude/longitude format logs warning and returns null")
    public void testConvertMapToPlaceWithInvalidCoordinateFormat() {
        Map<String, Object> map = new HashMap<>();
        map.put("latitude", "invalid");
        map.put("longitude", -105.0808);

        assertNull(nearRequest.convertMapToPlace(map));

        map.put("latitude", 40.5762);
        map.put("longitude", "invalid");

        assertNull(nearRequest.convertMapToPlace(map));
    }

    @Test
    @DisplayName("kjoshi01: buildResponse - No places within radius returns empty results")
    public void testBuildResponseWithNoResults() throws Exception {
        Map<String, Object> place = new HashMap<>();
        place.put("latitude", 0.0); 
        place.put("longitude", 0.0);
        nearRequest.setPlace(place);
        nearRequest.setDistance(1); 
        nearRequest.setEarthRadius(3959.0);
        nearRequest.setLimit(5);
        nearRequest.buildResponse();
        assertNotNull(nearRequest.getPlaces(), "Places should not be null even if no results.");
        assertEquals(0, nearRequest.getPlaces().size(), "Places should be empty when no matches are found.");
    }

    @Test
    @DisplayName("nolschro-TestBuildResponseWithEmptyPlace")
    public void testBuildResponseWithEmptyPlace() throws Exception {
        nearRequest.setPlace(new HashMap<>());
        nearRequest.setDistance(10);
        nearRequest.setEarthRadius(3959.0);
        nearRequest.setFormula("vincenty");
        nearRequest.setLimit(5);

        nearRequest.buildResponse();

        assertNull(nearRequest.getPlaces(), "Places should be null when place map is empty.");
        assertNull(nearRequest.getDistances(), "Distances should be null when place map is empty.");
    }


    @Test
    @DisplayName("nolschro-TestBuildResponseInvalidRadius")
    public void testBuildResponseInvalidRadius() throws Exception {
        Map<String, Object> place = new HashMap<>();
        place.put("latitude", 40.5762);
        place.put("longitude", -105.0808);
        place.put("name", "Test Location");
    
        nearRequest.setPlace(place);
        nearRequest.setDistance(10);
        nearRequest.setEarthRadius(-1.0); // Invalid radius
        nearRequest.setFormula("vincenty");
        nearRequest.setLimit(5);
    
        nearRequest.buildResponse();
    
        assertNull(nearRequest.getPlaces(), "Places should be null when earthRadius is invalid.");
        assertNull(nearRequest.getDistances(), "Distances should be null when earthRadius is invalid.");
    }
    


}
