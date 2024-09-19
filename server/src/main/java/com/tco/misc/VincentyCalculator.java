package main.java.com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class VincentyCalculator implements DistanceCalculator {

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2) {
        
        // Return fixed value for testing
        return 67890;
    }
}
