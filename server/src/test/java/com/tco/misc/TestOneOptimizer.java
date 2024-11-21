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

public class TestOneOptimizer {
    
    @Test 
    @DisplayName("c836890699: Test Construct Method")
    public void testConstruct() throws BadRequestException {
        TourConstruction oneOp = new OneOptimizer();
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
        Places optimizedCities = oneOp.construct(cities, earthRadius, formula, response);
        assertEquals(cities, optimizedCities);
    }

    @Test
    @DisplayName("nolschro-Test Optimization Completeness")
    public void testOptimizationCompleteness() throws BadRequestException {
    TourConstruction oneOp = new OneOptimizer();
    Places cities = new Places();
    Place cityA = new Place(39.0, -104.0);
    Place cityB = new Place(42.0, -110.0);
    Place cityC = new Place(-40.0, -104.0);
    cities.add(cityA);
    cities.add(cityB);
    cities.add(cityC);

    Places optimizedCities = oneOp.construct(cities, 6371.0, null, 0.7);

    assertTrue(optimizedCities.contains(cityA));
    assertTrue(optimizedCities.contains(cityB));
    assertTrue(optimizedCities.contains(cityC));
}

@Test
@DisplayName("nolschro-Test Empty List Handling")
public void testEmptyListHandling() throws BadRequestException {
    TourConstruction oneOp = new OneOptimizer();
    Places emptyCities = new Places();

    Places optimizedCities = oneOp.construct(emptyCities, 6371.0, null, 0.7);

    assertTrue(optimizedCities.isEmpty(), "The optimized list should be empty when input is empty.");
}
@Test
@DisplayName("kjoshi01-Test optimization with a single place")
public void testSinglePlace() throws BadRequestException {
    TourConstruction oneOp = new OneOptimizer();
    Places cities = new Places();
    cities.add(new Place(0.0, 0.0)); 

    Places optimizedCities = oneOp.construct(cities, 6371.0, null, 0.7);

    assertEquals(cities, optimizedCities, "Optimization should not modify a single city.");
}
@Test
@DisplayName("kjoshi01 - Test optimization on a line of cities")
public void testOptimizationLinear() throws BadRequestException {
    TourConstruction oneOp = new OneOptimizer();
    Places cities = new Places();
    cities.add(new Place(0.0, 0.0)); 
    cities.add(new Place(0.0, 3.0)); 
    cities.add(new Place(0.0, 2.0));
    cities.add(new Place(0.0, 1.0)); 

    Places optimizedCities = oneOp.construct(cities, 6371.0, null, 0.7);

    assertEquals(new Place(0.0, 0.0), optimizedCities.get(0)); 
    assertEquals(new Place(0.0, 1.0), optimizedCities.get(1)); 
    assertEquals(new Place(0.0, 3.0), optimizedCities.get(3)); 
} 
@Test
@DisplayName("kjoshi01 - Test optimization with a large number of places")
    public void testLargeNumberOfPlaces() throws BadRequestException {
    TourConstruction oneOp = new OneOptimizer();
    Places cities = new Places();
    for (int i = 0; i < 1000; i++) {
        cities.add(new Place(i * 1.0, i * -1.0));
    }
    Places optimizedCities = oneOp.construct(cities, 6371.0, null, 0.7);
    assertEquals(cities.size(), optimizedCities.size(), "The number of places should remain unchanged.");
    assertTrue(optimizedCities.containsAll(cities), "All original places should be present in the optimized tour.");
}




}