import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import com.tco.misc.GeographicCoordinate;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.HaversineCalculator;

import static java.lang.Math.toRadians;

import static org.junit.jupiter.api.Assertions.*;

public class TestHaversineCalculator {
    
    class Geo implements GeographicCoordinate {
        Double degreesLat;
        Double degreesLon;

        public Geo(Double lat, Double lon) {
            this.degreesLat = lat;
            this.degreesLon = lon;
        }

        public Double latRadians() {
            return toRadians(degreesLat);
        }
        public Double lonRadians() {
            return toRadians(degreesLon);
        }
    }

    final Geo origin = new Geo(0.,0.);
    final HaversineCalculator haversine = new HaversineCalculator(0.0);

    final static long small = 1L;
    final static long big = 100000000L;


    @Test 
    @DisplayName("Test Haversine Origin Output")
    public void testDistanceToOrigin() {
        assertEquals(0L, haversine.between(origin, origin, small));
        assertEquals(0L, haversine.between(origin, origin, big));
    }    
}


