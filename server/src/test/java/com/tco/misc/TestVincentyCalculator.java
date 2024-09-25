package com.tco.misc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.tco.misc.TestVincentyCalculator.between;

import static java.lang.Math.toRadians;
import static org.junit.jupiter.api.Assertions.*;

public class TestVincentyCalculator {

    class Geo implements GeographicCoordinate {
        Double degreesLatitude;
        Double degreeLongitude;

        public Geo(Double lat, Double lon){
            this.degreesLatitude = lat;
            this.degreeLongitude = lon;
        }

        public Double latRadians() { return toRadians(degreesLatitude); }
        public Double lonRadians() { return toRadians(degreeLongitude); }
    }

    final Geo origin = new Geo( lat: 0., lon: 0.);
    final Geo e180 = new Geo( lat: 0., lon: 180.);
    final Geo w180 = new Geo( lat: 0., lon: -180.);
    final Geo e90 = new Geo( lat: 0., lon: 90.);
    final Geo w90 = new Geo( lat: 0., lon: -90.);
    final Geo n90 = new Geo( lat: 90., lon: 0.);
    final Geo s90 = new Geo( lat: -90., lon: 0.);
    final Geo n45 = new Geo( lat: 45., lon: 0.);
    final Geo s45 = new Geo( lat: -45., lon: 0.);
    final Geo e45 = new Geo( lat: 0., lon: 45.);
    final Geo w45 = new Geo( lat: 0., lon: -45.);

    final static long small = 1L;
    final static long piSmall = Math.round(Math.PI * small);
    final static long piSmallHalf= Math.round(Math.PI / 2.0 * small);

    final static long big = 1000000000000L;
    final static long piBig = Math.round(Math.PI * big);
    final static long piBigHalf = Math.round(Math.PI / 2.0 * big);

    @Test
    @DisplayName("davematt: distance to self should be zero")
    public void testDistanceToSelf() {
        asserEquals( expected: 0L, actual: between( from: origin, to: origin,
        earthRadius: big ));
        assertEquals( expected: 0L, actual: between( from: origin, to: origin,
        earthRadius: small ));
    }

    @Test
    @DisplayName("davematt: distance to self should be zero")
    public void testDistanceToSamePlace() {
        asserEquals( expected: 0L, actual: between( from: e180, to: w180,
        earthRadius: big ));
        assertEquals( expected: 0L, actual: between( from: e180, to: w180,
        earthRadius: small));
    }     
