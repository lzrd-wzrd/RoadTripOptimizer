import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import com.tco.misc.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestDistanceCalculator {

    // Define a realistic earth radius in kilometers
    private static final double EARTH_RADIUS_KM = 6371.0;

    // Helper class to mock geographic coordinates
    class Geo implements GeographicCoordinate {
        Double degreesLat;
        Double degreesLon;

        public Geo(Double lat, Double lon) {
            this.degreesLat = lat;
            this.degreesLon = lon;
        }

        public Double latRadians() {
            return Math.toRadians(degreesLat);
        }

        public Double lonRadians() {
            return Math.toRadians(degreesLon);
        }
    }

    // Create a variety of test cases for geographic coordinates
    private final GeographicCoordinate origin = new Geo(0., 0.);
    private final GeographicCoordinate e180 = new Geo(0., 180.);
    private final GeographicCoordinate w180 = new Geo(0., -180.);
    private final GeographicCoordinate newYork = new Geo(40.7128, -74.0060);
    private final GeographicCoordinate paris = new Geo(48.8566, 2.3522);

    @Test
    @DisplayName("mallpass")
    public void testDistanceToSelf() {
        testZeroDistance(new VincentyCalculator(EARTH_RADIUS_KM));
        testZeroDistance(new HaversineCalculator(EARTH_RADIUS_KM));
        testZeroDistance(new CosinesCalculator(EARTH_RADIUS_KM));
    }

    @Test
    @DisplayName("mallpass")
    public void testAntipodalPoints() {
        double expectedDistance = Math.PI * EARTH_RADIUS_KM;
        testAntipodalDistance(new VincentyCalculator(EARTH_RADIUS_KM), expectedDistance);
        testAntipodalDistance(new HaversineCalculator(EARTH_RADIUS_KM), expectedDistance);
        testAntipodalDistance(new CosinesCalculator(EARTH_RADIUS_KM), expectedDistance);
    }

    @Test
    @DisplayName("mallpass")
    public void testNewYorkToParisDistance() {
        long expectedDistance = 5837L;
        testKnownDistance(new VincentyCalculator(EARTH_RADIUS_KM), newYork, paris, expectedDistance);
        testKnownDistance(new HaversineCalculator(EARTH_RADIUS_KM), newYork, paris, expectedDistance);
        testKnownDistance(new CosinesCalculator(EARTH_RADIUS_KM), newYork, paris, expectedDistance);
    }

    private void testZeroDistance(DistanceCalculator calculator) {
        assertEquals(0, calculator.between(origin, origin, EARTH_RADIUS_KM));
    }

    private void testAntipodalDistance(DistanceCalculator calculator, double expectedDistance) {
        assertEquals(Math.round(expectedDistance), calculator.between(origin, e180, EARTH_RADIUS_KM));
    }

    private void testKnownDistance(DistanceCalculator calculator, GeographicCoordinate coord1, GeographicCoordinate coord2, long expectedDistance) {
        long distance = calculator.between(coord1, coord2, EARTH_RADIUS_KM);
        assertEquals(expectedDistance, distance);
    }
}
