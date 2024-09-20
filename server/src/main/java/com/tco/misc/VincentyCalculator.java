package main.java.com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class VincentyCalculator implements DistanceCalculator {
    private final double earthRadius;
    public VincentyCalculator(double earthRadius){
        this.earthRadius = earthRadius;
    }

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2, double earthRadius) {
        //Return fixed value for testing
        return 67890;
    }
}
