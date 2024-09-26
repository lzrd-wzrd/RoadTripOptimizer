package com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class VincentyCalculator implements DistanceCalculator {
    private final double earthRadius;

    public VincentyCalculator(double earthRadius) {
        this.earthRadius = earthRadius;
    }

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2, double earthRadius) {
        // Use helper method to calculate the distance with the Haversine formula
        return calculateDistance(coord1, coord2);
    }

    private long calculateDistance(GeographicCoordinate coord1, GeographicCoordinate coord2) {
        double lat1 = coord1.latRadians();
        double lat2 = coord2.latRadians();
        double lon1 = coord1.lonRadians();
        double lon2 = coord2.lonRadians();

        return haversineDistance(lat1, lon1, lat2, lon2, earthRadius);
    }

    // Haversine formula to calculate the distance
    private long haversineDistance(double lat1, double lon1, double lat2, double lon2, double radius) {
        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(lat1) * Math.cos(lat2) * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        // Return distance in meters, rounded to the nearest whole number
        return (long) Math.floor(radius * c);
    }
}
