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

    @Test
    @DisplayName("nolschro-Test Zero Coordinates")
    public void testZeroCoordinates() {
        Place place = new Place(0.0, 0.0);
        assertEquals(0.0, place.latRadians(), 0.0001, "Latitude of 0 degrees should be 0 radians");
        assertEquals(0.0, place.lonRadians(), 0.0001, "Longitude of 0 degrees should be 0 radians");
    }

    @Test
    @DisplayName("nolschro-Test Boundary Latitude at 90 Degrees")
    public void testBoundaryLatitude() {
        Place place = new Place(90.0, 0.0);
        assertEquals(Math.PI / 2, place.latRadians(), 0.0001, "Latitude of 90 degrees should be π/2 radians");

        Place placeNegative = new Place(-90.0, 0.0);
        assertEquals(-Math.PI / 2, placeNegative.latRadians(), 0.0001, "Latitude of -90 degrees should be -π/2 radians");
    }

    @Test
    @DisplayName("nolschro-Test Boundary Longitude at 180 Degrees")
    public void testBoundaryLongitude() {
        Place place = new Place(0.0, 180.0);
        assertEquals(Math.PI, place.lonRadians(), 0.0001, "Longitude of 180 degrees should be π radians");

        Place placeNegative = new Place(0.0, -180.0);
        assertEquals(-Math.PI, placeNegative.lonRadians(), 0.0001, "Longitude of -180 degrees should be -π radians");
    }

    @Test
    @DisplayName("nolschro-Test Place Equality with Same Coordinates")
    public void testPlaceEquality() {
        Place place1 = new Place(39.7392, -104.9903);
        Place place2 = new Place(39.7392, -104.9903);

        assertEquals(place1, place2, "Two places with the same coordinates should be equal");
    }

    @Test
    @DisplayName("nolschro-Test Place Inequality with Different Coordinates")
    public void testPlaceInequality() {
        Place place1 = new Place(39.7392, -104.9903);
        Place place2 = new Place(40.7128, -74.0060);

        assertNotEquals(place1, place2, "Two places with different coordinates should not be equal");
    }

    @Test
    @DisplayName("nolschro-Test toString Representation")
    public void testToStringRepresentation() {
        Place place = new Place(39.7392, -104.9903);
        String expectedString = "Place{name='null', latitude=39.7392, longitude=-104.9903}";

        assertEquals(expectedString, place.toString(), "The string representation should match the expected format");
    }
}
