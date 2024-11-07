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

}
