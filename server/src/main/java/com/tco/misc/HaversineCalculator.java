package main.java.com.tco.misc;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;

public class HaversineCalculator implements DistanceCalculator {

    @Override
    public long between(GeographicCoordinate coord1, GeographicCoordinate coord2) {
        // Return a fixed value for testing purposes
        return 12345L;
    }
}
