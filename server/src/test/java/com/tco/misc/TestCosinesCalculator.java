import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import com.tco.misc.GeographicCoordinate;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.CosinesCalculator;
import com.tco.requests.Place;

import static java.lang.Math.toRadians;

import static org.junit.jupiter.api.Assertions.*;

public class TestCosinesCalculator {
    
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
    final CosinesCalculator cosines = new CosinesCalculator(0.0);

    final static long small = 1L;
    final static long big = 100000000L;


    @Test 
    @DisplayName("c836890699: Test Cosines Origin Output")
    public void testDistanceToOrigin() {
        assertEquals(0L, cosines.between(origin, origin, small));
        assertEquals(0L, cosines.between(origin, origin, big));
    }

    @Test
    @DisplayName("mckone52: ensure rounding is correct")
    public void testRoundingInCosineCalculator(){
        double earthRadius = 6371.0;
        DistanceCalculator calculator = new CosinesCalculator(earthRadius);
        GeographicCoordinate denver = new Geo(39.7392, -104.9903);
        GeographicCoordinate boulder = new Geo(40.0150, -105.2705);
        long calculatedDistance = calculator.between(denver,boulder,earthRadius);
        long expectedDistance = 39;
        assertEquals(expectedDistance, calculatedDistance, "rounded distance calculation is incorrect");

    }

    @Test
        @DisplayName("nolschro: test correct distance calculation")
        public void testCorrectDistanceInCosineCalculator() {
            double earthRadius = 6371.0;
            DistanceCalculator calculator = new CosinesCalculator(earthRadius);
            GeographicCoordinate losAngeles = new Geo(34.0522, -118.2437);
            GeographicCoordinate newYork = new Geo(40.7128, -74.0060);
            double calculatedDistance = calculator.between(losAngeles, newYork, earthRadius);
            double expectedDistance = 3936.0; // Approximate distance between Los Angeles and New York in kilometers
            assertEquals(expectedDistance, calculatedDistance, 1.0, "calculated distance is incorrect");
        }

        @Test
    @DisplayName("nolschro-Test Zero Distance Between Same Places")
    public void testZeroDistanceBetweenSamePlaces() {
        double earthRadiusKm = 6371.0; // Earth radius in kilometers
        DistanceCalculator calculator = new CosinesCalculator(earthRadiusKm);
        Place cityA = new Place(39.0, -104.0);

        long distance = calculator.between(cityA, cityA, earthRadiusKm);

        assertEquals(0, distance, "Distance between the same place should be zero");
    }

    @Test
    @DisplayName("nolschro-Test Maximum Possible Distance")
    public void testMaximumPossibleDistance() {
        double earthRadiusKm = 6371.0; // Earth radius in kilometers
        DistanceCalculator calculator = new CosinesCalculator(earthRadiusKm);
        Place cityA = new Place(0.0, 0.0);
        Place cityB = new Place(0.0, 180.0);

        long distance = calculator.between(cityA, cityB, earthRadiusKm);

        // Earth's diameter is approximately 20015 kilometers
        assertEquals(20015, distance, "Distance should approximate Earth's diameter in kilometers");
    }

}
