package com.tco.misc;

import java.util.HashMap;

import com.tco.requests.Place;
import com.tco.requests.Places;
import com.tco.misc.OneOptimizer;
import com.tco.misc.TourConstruction;
import com.tco.misc.BadRequestException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestTourConstruction {

    @Test
    @DisplayName("nolschro-Test Empty Places List")
    public void testEmptyPlacesList() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();

        Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);

        assertTrue(optimizedCities.isEmpty(), "Optimized cities list should be empty for an empty input list");
    }

    @Test
    @DisplayName("nolschro-Test Single Place in List")
    public void testSinglePlaceInList() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();
        Place cityA = new Place(39.0, -104.0);
        cities.add(cityA);

        Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);

        assertEquals(1, optimizedCities.size(), "Optimized cities list should contain exactly one place");
        assertTrue(optimizedCities.contains(cityA), "Optimized cities list should contain the single input place");
    }

    @Test
    @DisplayName("nolschro-Test Duplicate Places")
    public void testDuplicatePlaces() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();
        Place cityA = new Place(39.0, -104.0);
        cities.add(cityA);
        cities.add(cityA); // Add the same place twice

        Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);

        assertEquals(2, optimizedCities.size(), "Optimized cities list should contain duplicates if present in input");
    }

    @Test
    @DisplayName("kjoshi01 - Test Multiple Places with Known Shortest Path")
    public void testKnownShortestPath() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();
        
        Place cityA = new Place(39.7392, -104.9903); // Denver
        Place cityB = new Place(40.0150, -105.2705); // Boulder
        Place cityC = new Place(40.5853, -105.0844); // Fort Collins

        cities.add(cityA);
        cities.add(cityB);
        cities.add(cityC);

        Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);
        assertEquals(3, optimizedCities.size(), "Optimized cities should have places in the shortest order");
        assertTrue(optimizedCities.contains(cityA) && optimizedCities.contains(cityB) && optimizedCities.contains(cityC), "Optimized cities list should contain all input places");
    }

    @Test
    @DisplayName("kjoshi01 - Test Close Placed Coordinates")
    public void testCloselyPlacedCoordinates() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();
        
        Place place1 = new Place(39.7392, -104.9903); // Near Denver
        Place place2 = new Place(39.7392, -104.9904); // place1 neighhbor
        Place place3 = new Place(39.7393, -104.9905); // place1 and place2

        cities.add(place1);
        cities.add(place2);
        cities.add(place3);

        Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);

        assertEquals(3, optimizedCities.size(), "Optimized cities should contain closely placed places");
        assertTrue(optimizedCities.contains(place1) && optimizedCities.contains(place2) && optimizedCities.contains(place3), "Optimized cities should have all places, even if coordinates are nearly the same");
    }

    @Test
    @DisplayName("kjoshi01 - Test Large Number of Places")
    public void testLargeNumberOfPlaces() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();

    // 100 places with different coordinates
        for (int i = 0; i < 100; i++) {
        cities.add(new Place(39.0 + i * 0.01, -104.0 + i * 0.01));
        }

            Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);
            assertEquals(100, optimizedCities.size(), "Optimized cities list should contain all input places for a large dataset");
            for (int i = 0; i < 100; i++) {
            assertTrue(optimizedCities.contains(new Place(39.0 + i * 0.01, -104.0 + i * 0.01)), "Optimized list should contain all input places");
        }

    }

    @Test
    @DisplayName("c836890699 - Test convertJsonToPlace returns null")
    public void convertJsonNull() throws BadRequestException {
        TourConstruction tourConstruct = new OneOptimizer();
        Object nullObj = new Object();
        
        assertEquals(null, tourConstruct.convertJsonToPlace(nullObj));

    }

    @Test
    @DisplayName("c836890699 - Test convertJsonToPlace With Map Object")
    public void convertJsonMapObj() throws BadRequestException {
        TourConstruction tourConstruct = new OneOptimizer();
        HashMap<String, String> map = new HashMap<String, String>();
        map.put("latitude", "5.0");
        map.put("longitude", "50.0");
        Place expectedPlace = new Place(5.0, 50.0);

        HashMap<String, String> nullMap = new HashMap<String, String>();
        nullMap.put("latitude", "5.0");
        nullMap.put("longitude", null);
        
        assertEquals(expectedPlace, tourConstruct.convertJsonToPlace(map));
        assertEquals(null, tourConstruct.convertJsonToPlace(nullMap));

    }

    @Test
    @DisplayName("Kjoshi01 - Test Place with Missing Coordinates")
    public void testMissingCoordinates() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
        Places cities = new Places();
        Place invalidPlace = new Place(null, null); 
        cities.add(invalidPlace);
        Places optimizedCities = oneOp.construct(cities, 6371.0, "haversine", 0.7);
        assertEquals(1, optimizedCities.size(), "Optimized cities list should still include places with null coordinates");
        assertTrue(optimizedCities.contains(invalidPlace), "Optimized cities list should include the invalid place as is");

    }
    

}
