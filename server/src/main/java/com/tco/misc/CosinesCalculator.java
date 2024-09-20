package main.java.com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class CosinesCalculator implements DistanceCalculator {
    private final double earthRadius;

    public CosinesCalculator(double earthRadius) {
        this.earthRadius = earthRadius;
    }

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2, double earthRadius) {
        //Returns fixed value for testing
        return 54321;
    }
}
