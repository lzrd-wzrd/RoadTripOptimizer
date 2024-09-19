package com.tco.requests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import com.tco.requests.Place;

import static org.junit.jupiter.api.Assertions.*;

public class TestPlace {


    
    @Test
    @DisplayName("Test positive latitude")
    public void testLatRadians() {
        Place place = new Place(90.0, 0.0);
        assertEquals(Math.PI / 2, place.latRadians(), 0.0001);
    }

    @Test
    @DisplayName("Test positive longitude")
    public void testLonRadians() {
        Place place = new Place(0.0, 180.0);
        assertEquals(Math.PI, place.lonRadians(), 0.0001);
    }

    @Test
    @DisplayName("Test negative latitude")
    public void testNegativeLatRadians() {
        Place place = new Place(-45.0, 0.0); 
        assertEquals(-Math.PI / 4, place.latRadians(), 0.0001);
    }

    @Test
    @DisplayName("Test negative longitude")
    public void testNegativeLonRadians() {
        Place place = new Place(0.0, -90.0);
        assertEquals(-Math.PI / 2, place.lonRadians(), 0.0001);
    }
}
