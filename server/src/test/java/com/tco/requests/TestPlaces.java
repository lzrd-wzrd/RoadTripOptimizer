package com.tco.requests;
import com.tco.requests.Place;
import com.tco.requests.Places;

import java.util.List;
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
    @Test
@DisplayName("mckone52: Test finding nearby places within a given radius")
public void testFindNearbyPlacesWithinRadius() {
    Places places = new Places();
    places.add(new Place(50.0, -105.0));  // within radius
    places.add(new Place(51.0, -106.0));  // within radius
    places.add(new Place(90.0, 0.0));     // outside radius

    List<Place> nearbyPlaces = places.findNearbyPlaces(50.0, -105.0, 100);  // radius in miles

    assertEquals(2, nearbyPlaces.size());
    assertEquals("50.0", nearbyPlaces.get(0).get("latitude"));
    assertEquals("-105.0", nearbyPlaces.get(0).get("longitude"));
    assertEquals("51.0", nearbyPlaces.get(1).get("latitude"));
    assertEquals("-106.0", nearbyPlaces.get(1).get("longitude"));
}




}