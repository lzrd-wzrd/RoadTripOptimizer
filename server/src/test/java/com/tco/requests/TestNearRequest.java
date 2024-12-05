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
}
