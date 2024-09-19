package main.java.com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class CosinesCalculator implements DistanceCalculator {

    @Override 
    public long beween(GeographicCoordinate coord1, GeographicCoordinate coord2) {
        // Returning fixed value for testing
        return 54321;
    }
}
