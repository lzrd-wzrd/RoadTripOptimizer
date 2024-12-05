import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import com.tco.misc.Select;
import static org.junit.Assert.fail;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;


public class TestSelect {

    @Test
    @DisplayName("mckone52")
    public void testNearBasicQuery() {
        double minLat = -10.0;
        double maxLat = 10.0;
        double minLon = -20.0;
        double maxLon = 20.0;
        int limit = 5;
        
        String expectedQuery = "SELECT id, name, latitude, longitude FROM world " +
                               "WHERE latitude BETWEEN -10.0 AND 10.0 " +
                               "AND longitude BETWEEN -20.0 AND 20.0 " +
                               "ORDER BY id ASC " +
                               "LIMIT 5;";
        assertEquals(expectedQuery, Select.near(minLat, maxLat, minLon, maxLon, limit));
    }
    
    @Test
    @DisplayName("mckone52")
    public void testNearWithZeroLimit() {
        double minLat = 0.0;
        double maxLat = 50.0;
        double minLon = -50.0;
        double maxLon = 50.0;
        int limit = 0;
        
        String expectedQuery = "SELECT id, name, latitude, longitude FROM world " +
                               "WHERE latitude BETWEEN 0.0 AND 50.0 " +
                               "AND longitude BETWEEN -50.0 AND 50.0 " +
                               "ORDER BY id ASC " +
                               "LIMIT 0;";
        assertEquals(expectedQuery, Select.near(minLat, maxLat, minLon, maxLon, limit));
    }
    @Test
    @DisplayName("mckone52:Query with Negative Latitude and Longitude")
    public void testNearNegativeCoordinates() {
        double minLat = -90.0;
        double maxLat = -45.0;
        double minLon = -180.0;
        double maxLon = -90.0;
        int limit = 10;
        
        String expectedQuery = "SELECT id, name, latitude, longitude FROM world " +
                               "WHERE latitude BETWEEN -90.0 AND -45.0 " +
                               "AND longitude BETWEEN -180.0 AND -90.0 " +
                               "ORDER BY id ASC " +
                               "LIMIT 10;";
        assertEquals(expectedQuery, Select.near(minLat, maxLat, minLon, maxLon, limit));
    }
    
    @Test
@DisplayName("nolschro-TestNearInvalidCoordinates")
public void testNearInvalidCoordinates() {
    double minLat = -100.0; // Invalid latitude
    double maxLat = 100.0;  // Invalid latitude
    double minLon = -200.0; // Invalid longitude
    double maxLon = 200.0;  // Invalid longitude
    int limit = 5;

    boolean exceptionThrown = false;
    try {
        Select.near(minLat, maxLat, minLon, maxLon, limit);
    } catch (IllegalArgumentException e) {
        exceptionThrown = true;
    }

    if (!exceptionThrown) {
        throw new RuntimeException("Expected IllegalArgumentException was not thrown.");
    }
}

@Test
@DisplayName("nolschro-TestNearNoMatchingResults")
public void testNearNoMatchingResults() {
    double minLat = 90.0;
    double maxLat = 90.1;
    double minLon = 180.0;
    double maxLon = 180.1;
    int limit = 5;

    String expectedQuery = "SELECT id, name, latitude, longitude FROM world " +
                           "WHERE latitude BETWEEN 90.0 AND 90.1 " +
                           "AND longitude BETWEEN 180.0 AND 180.1 " +
                           "ORDER BY id ASC " +
                           "LIMIT 5;";
    String actualQuery = Select.near(minLat, maxLat, minLon, maxLon, limit);

    if (actualQuery == null) {
        throw new RuntimeException("Actual query is null.");
    }
    if (!actualQuery.equals(expectedQuery)) {
        throw new RuntimeException("Generated query does not match expected query.");
    }
}
 
}
