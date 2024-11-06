package com.tco.misc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import com.tco.requests.Place;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestVincentyCalculator {

    class Geo implements GeographicCoordinate {
        Double degreesLatitude;
        Double degreeLongitude;

        public Geo(Double lat, Double lon) {
            this.degreesLatitude = lat;
            this.degreeLongitude = lon;
        }

        public Double latRadians() { return Math.toRadians(degreesLatitude); }
        public Double lonRadians() { return Math.toRadians(degreeLongitude); }
    }

    final Geo origin = new Geo(0., 0.);
    final Geo e180 = new Geo(0., 180.);
    final Geo w180 = new Geo(0., -180.);
    final Geo e90 = new Geo(0., 90.);
    final Geo w90 = new Geo(0., -90.);
    final Geo n90 = new Geo(90., 0.);
    final Geo s90 = new Geo(-90., 0.);
    final Geo n45 = new Geo(45., 0.);
    final Geo s45 = new Geo(-45., 0.);
    final Geo e45 = new Geo(0., 45.);
    final Geo w45 = new Geo(0., -45.);

    final static long small = 1L;
    final static long big = 1000000000000L;

    // Create an instance of VincentyCalculator
    final VincentyCalculator calculatorBig = new VincentyCalculator(big);
    final VincentyCalculator calculatorSmall = new VincentyCalculator(small);

    @Test
    @DisplayName("kjoshi01: distance to self should be zero")
    public void testDistanceToSelf() {
        assertEquals(0L, calculatorBig.between(origin, origin, big));
        assertEquals(0L, calculatorSmall.between(origin, origin, small));
    }

    @Test
    @DisplayName("kjoshi01: distance to same place should be zero")
    public void testDistanceToSamePlace() {
        assertEquals(0L, calculatorBig.between(e180, w180, big));
        assertEquals(0L, calculatorSmall.between(e180, w180, small));
    }
    @Test
    @DisplayName("mckone52: Antipodal points should return half of Earth's circumference")
    public void testAntipodalPoints(){
        double expectedDistance = Math.PI * big; 
        assertEquals(Math.round(expectedDistance), calculatorBig.between(origin, e180, big));

    }
    @Test
    @DisplayName("mckone52: New York to Paris distance")
    public void testNewYorkToParis(){
        double realisticEarthRadius = 6371.0;
        VincentyCalculator calculatorRealistic = new VincentyCalculator(realisticEarthRadius);
        Geo newYork = new Geo(40.7128, -74.0060);
        Geo paris = new Geo(48.8566, 2.3522);
        long expectedDistance = 5837L;
        assertEquals(expectedDistance, calculatorRealistic.between(newYork, paris, realisticEarthRadius));
}

@Test
@DisplayName("nolschro-Test Zero Distance Between Same Places (Vincenty)")
public void testZeroDistanceBetweenSamePlaces() {
    double earthRadiusKm = 6371.0; // Earth radius in kilometers
    DistanceCalculator calculator = new VincentyCalculator(earthRadiusKm);
    Place cityA = new Place(39.0, -104.0);

    long distance = calculator.between(cityA, cityA, earthRadiusKm);

    assertEquals(0, distance, "Distance between the same place should be zero");
}

@Test
@DisplayName("nolschro-Test Maximum Possible Distance (Vincenty)")
public void testMaximumPossibleDistance() {
    double earthRadiusKm = 6371.0; // Earth radius in kilometers
    DistanceCalculator calculator = new VincentyCalculator(earthRadiusKm);
    Place cityA = new Place(0.0, 0.0);
    Place cityB = new Place(0.0, 180.0);

    long distance = calculator.between(cityA, cityB, earthRadiusKm);

    // Earth's diameter is approximately 20015 kilometers
    assertEquals(20015, distance, "Distance should approximate Earth's diameter in kilometers");
}

}
