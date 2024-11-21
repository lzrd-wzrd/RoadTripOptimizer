package com.tco.misc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import com.tco.requests.Place;
import com.tco.requests.Places;
import com.tco.misc.Database;

public class TestDatabase {

    @Test 
    @DisplayName("c836890699: Testing near method")
    public void testNearMethod() throws Exception {
        double minLat = 20.0;
        double maxLat = 30.0;
        double minLong = 80.0;
        double maxLong = 90.0;
        Database db = new Database();
        Places actual = db.near(minLat, maxLat, minLong, maxLat);
        assertTrue(actual instanceof Places);
    }
    @Test 
    @DisplayName("c836890699: Testing find method")
    public void testFindMethod() throws Exception {
        String match = "salt lake city";
        int limit = 2;
        Database db = new Database();
        Places actual = db.find(match, limit);
        assertTrue(actual instanceof Places);
    }

    @Test
    @DisplayName("nolschro-Test near method with valid coordinates")
    public void testNearValidCoordinates() throws Exception {
        double minLat = 10.0;
        double maxLat = 50.0;
        double minLon = -120.0;
        double maxLon = -70.0;
        Database db = new Database();
        Places actual = db.near(minLat, maxLat, minLon, maxLon);
        assertNotNull(actual, "The result should not be null for valid coordinates");
        assertTrue(actual.size() > 0, "Expected non-empty result for valid coordinates");
    }

    @Test
    @DisplayName("nolschro-Test near method with no results")
    public void testNearNoResults() throws Exception {
        double minLat = -90.0;
        double maxLat = -80.0;
        double minLon = -180.0;
        double maxLon = -170.0;
        Database db = new Database();
        Places actual = db.near(minLat, maxLat, minLon, maxLon);
        assertNotNull(actual, "The result should not be null even if no results are found");
        assertEquals(0, actual.size(), "Expected an empty result for a range with no data");
    }

    @Test
    @DisplayName("nolschro-Test find method with valid input")
    public void testFindValidInput() throws Exception {
        String match = "New York";
        int limit = 5;
        Database db = new Database();
        Places actual = db.find(match, limit);
        assertNotNull(actual, "The result should not be null for a valid match");
        assertTrue(actual.size() > 0, "Expected at least one result for a valid match");
    }

    @Test
    @DisplayName("nolschro-Test find method with no matches")
    public void testFindNoMatches() throws Exception {
        String match = "NonExistentPlace";
        int limit = 5;
        Database db = new Database();
        Places actual = db.find(match, limit);
        assertNotNull(actual, "The result should not be null even if no matches are found");
        assertEquals(0, actual.size(), "Expected an empty result for a non-existent match");
    }

    @Test
    @DisplayName("nolschro-Test find method with zero limit")
    public void testFindZeroLimit() throws Exception {
        String match = "Salt Lake City";
        int limit = 0;
        Database db = new Database();
        Places actual = db.find(match, limit);
        assertNotNull(actual, "The result should not be null for a zero limit");
        assertEquals(0, actual.size(), "Expected an empty result for a limit of zero");
    }

}
