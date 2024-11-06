package com.tco.misc;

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
}
