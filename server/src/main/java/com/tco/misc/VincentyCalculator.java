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
        double lat1 = coord1.latRadians();
        double lat2 = coord2.latRadians();
        double lon1 = coord1.lonRadians();
        double lon2 = coord2.lonRadians();

        double dLon = lon2 - lon1;
        double cosLat1 = Math.cos(lat1);
        double cosLat2 = Math.cos(lat2);
        double sinLat1 = Math.sin(lat1);
        double sinLat2 = Math.sin(lat2);

        double a = Math.pow(cosLat2 * Math.sin(dLon), 2) + Math.pow(cosLat1 * sinLat2 - sinLat1 * cosLat2 * Math.cos(dLon), 2);
        double b = sinLat1 * sinLat2 + cosLat1 * cosLat2 * Math.cos(dLon);
        double centralAngle = Math.atan2(Math.sqrt(a), b);

        // Return distance rounded to the nearest whole number
        return (long) Math.round(earthRadius * centralAngle);
    }
}
