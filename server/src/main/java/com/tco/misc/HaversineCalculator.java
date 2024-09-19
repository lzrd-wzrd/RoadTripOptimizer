package com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class HaversineCalculator implements DistanceCalculator {
    private final earthRadius;

    public HaversineCalculator(){
        this.earthRadius = 6371.0; //earthradius in KM
    }
    public HaversineCalculator(double earthRadius){
        this.earthRadius = earthRadius;
    }

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2) {
        double lat1 = coord1.latRadians();
        double lat2 = coord2.latRadians();
        double lon1 = coord1.lonRadians();
        double lon2 = coord2.lonRadians();

        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;
        double haversineValue = Math.sin(dLat/2) * Math.sin(dLat/2) + Math.cos(lat1) * Math.cos(lat2) * Math.sin(dLon/2) * Math.sin(dLon/2);
        double centralAngle = 2 * Math.atan2(Math.sqrt(haversineValue), Math.sqrt(1-haversineValue));
        return (long) (earthRadius * centralAngle);
    }
}
