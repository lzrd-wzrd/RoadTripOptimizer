package com.tco.requests;
import com.tco.requests.Place;
import com.tco.requests.Places;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class TestPlaces {

    @Test
    @DisplayName("Test adding places to the list")
    public void testAddPlace() {
        Places places = new Places();
        Place place1 = new Place(50.0, -105.0);
        places.add(place1);
        assertEquals(1, places.size());
        assertEquals("50.0", places.get(0).get("latitude"));
        assertEquals("-105.0", places.get(0).get("longitude"));
    }

    @Test
    @DisplayName("Test adding multiple places to the list")
    public void testAddMultiplePlaces() {
        Places places = new Places();
        Place place1 = new Place(50.0, -105.0);
        Place place2 = new Place(90.0, 0.0);
        places.add(place1);
        places.add(place2);
        assertEquals(2, places.size());
        assertEquals("50.0", places.get(0).get("latitude"));
        assertEquals("-105.0", places.get(0).get("longitude"));
        assertEquals("90.0", places.get(1).get("latitude"));
        assertEquals("0.0", places.get(1).get("longitude"));
    }

    @Test
    @DisplayName("Test empty Places list")
    public void testEmptyPlacesList() {
        Places places = new Places();
        assertTrue(places.isEmpty());
    }
}