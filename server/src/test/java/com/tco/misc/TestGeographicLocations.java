import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import com.tco.requests.Place;
import com.tco.requests.Places;
import com.tco.misc.GeographicLocations;
import com.tco.request.Distances;


public class TestGeographicLocations {

    private Place centerPlace;
    private Double earthRadius;
    private int limit;
    private String formula;

    @BeforeEach
    public void setUp() {
        // Assuming Place constructor only takes latitude and longitude as Doubles
        centerPlace = new Place(40.748817, -73.985428); // Use Double values only for lat and lon
        earthRadius = 6371.0;
        limit = 5;
        formula = "vincenty";
    }

    @Test
    @DisplayName("mckone52: Test basic functionality of 'near' method within a 50 km range")
    public void testNearBasicFunctionality() throws Exception {
        int distance = 50;
        Places nearbyPlaces = GeographicLocations.near(centerPlace, distance, earthRadius, formula, limit);
        assertTrue(nearbyPlaces.size() <= limit, "Number of places returned should be within the limit.");
        
        nearbyPlaces.forEach(place -> {
            double lat = place.getLatitude();
            double lon = place.getLongitude();
            double calculatedDistance = calculateDistance(lat, lon, centerPlace);
            assertTrue(calculatedDistance <= distance, "Place should be within the specified distance.");
        });
    }
    @Test
    @DisplayName("mckone52: Test with zero distance (expecting only the center place or no results)")
    public void testNearEdgeCases() throws Exception {
        int zeroDistance = 0;
        Places zeroDistancePlaces = GeographicLocations.near(centerPlace, zeroDistance, earthRadius, formula, limit);
        assertEquals(0, zeroDistancePlaces.size(), "Expected no places within zero distance.");
        int largeDistance = 10000; // 10,000 km
        Places allNearbyPlaces = GeographicLocations.near(centerPlace, largeDistance, earthRadius, formula, limit);
        assertTrue(allNearbyPlaces.size() <= limit, "Should return results within the specified limit even for large distances.");
    }
    @Test
    @DisplayName("Kjoshi01: Test high-latitude handling near the North Pole")
    public void testHighLatitudeNearNorthPole() throws Exception {
        Place northPolePlace = new Place(89.9, 135.0); // Near North Pole
        int distance = 100; 
        Places nearbyPlaces = GeographicLocations.near(northPolePlace, distance, earthRadius, formula, limit);
        nearbyPlaces.forEach(place -> {
        double calculatedDistance = calculateDistance(place.getLatitude(), place.getLongitude(), northPolePlace);
        assertTrue(calculatedDistance <= distance, "Place should be within the specified distance near the North Pole.");
    });
}
@Test
@DisplayName("mckone52: Test near() with null formula (should default to vincenty)")
public void testNearWithNullFormula() throws Exception {
    int distance = 50;
    Places nearbyPlaces = GeographicLocations.near(centerPlace, distance, earthRadius, null, limit);
    assertTrue(nearbyPlaces.size() <= limit, "Number of places should respect the limit.");
}


    // Define the distance calculation function using the Haversine formula or similar.
    private double calculateDistance(double lat, double lon, Place centerPlace) {
        double centerLat = centerPlace.getLatitude();
        double centerLon = centerPlace.getLongitude();
        
        // Example Haversine formula calculation
        double dLat = Math.toRadians(lat - centerLat);
        double dLon = Math.toRadians(lon - centerLon);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(Math.toRadians(centerLat)) * Math.cos(Math.toRadians(lat)) *
                   Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return earthRadius * c;
    }

    @Test
    @DisplayName("kjoshi01 - Simple test: Verify near() returns no places for zero distance")
    public void testNearZeroDistance() throws Exception {
        int distance = 0; // Zero distance
        Places result = GeographicLocations.near(centerPlace, distance, earthRadius, formula, limit);
        assertTrue(result.isEmpty(), "Expected no places to be returned for zero distance.");
    }

    @Test
    @DisplayName("c836890699 - Test Distances Method")
    public void testDistances() throws Exception {
        Places places = new Places();
        Place thisPlace = new Place(0.0, 0.0);
        places.add(new Place(0.0, 90.0));
        places.add(new Place(90.0, 0.0));
        Distances actualDist = GeographicLocations.distances(thisPlace, places, earthRadius, formula);
        Distances expectedDistances = new Distances();
        expectedDistances.add(10008L);
        expectedDistances.add(10008L);
        assertEquals(expectedDistances, actualDist);

    }

    @Test
    @DisplayName("c836890699 - Test Find Method")
    public void testFind() throws Exception {
        String match = "Denver";
        Places foundPlaces = GeographicLocations.find(match, 1);
        Places expectedPlaces = new Places();
        Place expPlace = new Place(39.727500915527344, -104.99099731445312);
        expPlace.put("id", "CO35");
        expPlace.put("name", "Denver Health Heliport");
        expectedPlaces.add(expPlace);
        assertEquals(expectedPlaces, foundPlaces);
    }

    @Test
    @DisplayName("c836890699 - Test Found Method")
    public void testFound() throws Exception {
        Integer found = GeographicLocations.found("Denver");
        Integer expectedFound = 7;
        assertEquals(expectedFound, found);
    }
}