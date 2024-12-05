package com.tco.misc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import com.tco.requests.Places;
import com.tco.requests.Place;
import com.tco.misc.TourConstruction;
import com.tco.misc.OneOptimizer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.BadRequestException;

public class TestNoOptimizer {
    
    @Test 
    @DisplayName("c836890699: Test Construct Method")
    public void testConstruct() throws BadRequestException {
        TourConstruction noOp = new OneOptimizer();
        Places cities = new Places();
        double earthRadius = 6371.0;
        String formula = null;
        Double response = 0.7;
        Place cityA = new Place(39.0, -104.0);
        Place cityB = new Place(42.0, -110.0);
        Place cityC = new Place(-40.0, -104.0);
        Place cityD = new Place(5.0, 100.0);
        cities.add(cityA);
        cities.add(cityB);
        cities.add(cityC);
        cities.add(cityD);
        Places optimizedCities = noOp.construct(cities, earthRadius, formula, response);
        assertEquals(cities, optimizedCities);
    }

    @Test
    @DisplayName("nolschro-Test No Alteration in NoOptimizer")
    public void testNoAlteration() throws BadRequestException {
    TourConstruction noOp = new OneOptimizer();
    Places cities = new Places();
    Place cityA = new Place(39.0, -104.0);
    Place cityB = new Place(42.0, -110.0);
    cities.add(cityA);
    cities.add(cityB);

    int originalSize = cities.size();

    Places optimizedCities = noOp.construct(cities, 6371.0, null, 0.7);

    assertEquals(originalSize, optimizedCities.size());
    assertEquals(cityA, optimizedCities.get(0));
    assertEquals(cityB, optimizedCities.get(1));
}
    @Test
    @DisplayName("mallpass: Empty Places List")
    public void testEmptyPlacesList() throws BadRequestException {
        TourConstruction noOp = new NoOptimizer();
        Places emptyPlaces = new Places();
        
        Places result = noOp.construct(emptyPlaces, 6371.0, null, 0.7);
        
        assertEquals(0, result.size());
        assertSame(emptyPlaces, result);
    }
    @Test
    @DisplayName("kjoshi01-Test Handling of a Single Place")
    public void testSinglePlace() throws BadRequestException {
        TourConstruction noOp = new NoOptimizer();
        Places cities = new Places();
        Place singleCity = new Place(39.0, -104.0);
        cities.add(singleCity);

        Places result = noOp.construct(cities, 6371.0, null, 0.7);

        assertEquals(1, result.size(), "The result should contain exactly one place.");
        assertSame(cities, result, "The result should reference the same object as the input.");
        assertEquals(singleCity, result.get(0), "The single city should remain unchanged.");
    }
    @Test
    @DisplayName("kjoshi01 -Test Handling of Large Number of Places")
    public void testLargeNumberOfPlaces() throws BadRequestException {
        TourConstruction noOp = new NoOptimizer();
        Places cities = new Places();
        for (int i = 0; i < 1000; i++) {
        cities.add(new Place(i * 1.0, i * -1.0));
    }
        Places result = noOp.construct(cities, 6371.0, null, 0.7);
        assertEquals(1000, result.size(), "The result should contain all 1000 places.");
        assertSame(cities, result, "The result should reference the same object as the input.");
}
@Test
@DisplayName("mckone52: Test Null Place in Places List")
public void testNullPlaceInPlacesList() throws BadRequestException {
    TourConstruction noOp = new NoOptimizer();
    Places cities = new Places();
    Place cityA = new Place(39.0, -104.0);
    cities.add(cityA);
    cities.add(null); // Add a null place

    Places result = noOp.construct(cities, 6371.0, null, 0.7);

    assertEquals(2, result.size(), "The result should contain the same number of places as the input.");
    assertEquals(cityA, result.get(0), "The first place should remain unchanged.");
    assertNull(result.get(1), "The second place should still be null.");
    assertSame(cities, result, "The result should reference the same object as the input.");
}
@Test
@DisplayName("mckone52: Test Handling of Identical Coordinates")
public void testIdenticalPlaces() throws BadRequestException {
    TourConstruction noOp = new NoOptimizer();
    Places cities = new Places();
    Place cityA = new Place(39.0, -104.0);
    Place cityB = new Place(39.0, -104.0); // Identical to cityA
    cities.add(cityA);
    cities.add(cityB);

    Places result = noOp.construct(cities, 6371.0, null, 0.7);

    assertEquals(2, result.size(), "The result should contain all places, including duplicates.");
    assertSame(cities, result, "The result should reference the same object as the input.");
    assertEquals(cityA, result.get(0), "The first place should remain unchanged.");
    assertEquals(cityB, result.get(1), "The second place should remain unchanged.");
}



}
