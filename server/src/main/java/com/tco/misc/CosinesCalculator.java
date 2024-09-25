package main.java.com.tco.misc; // Ensuring the package matches the import in DistanceRequest

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class CosinesCalculator implements DistanceCalculator {
    private final double earthRadius;

    public CosinesCalculator(double earthRadius) {
        this.earthRadius = earthRadius;
    }

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2, double earthRadius) {
        double lat1 = coord1.latRadians();
        double lat2 = coord2.latRadians();
        double lon1 = coord1.lonRadians();
        double lon2 = coord2.lonRadians();

        double cosValue = Math.sin(lat1) * Math.sin(lat2) + Math.cos(lat1) * Math.cos(lat2) * Math.cos(lon1 - lon2);
        double centralAngle = Math.acos(cosValue);

        return (long) (earthRadius * centralAngle);
    }
}
