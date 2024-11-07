package com.tco.misc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import com.tco.misc.TourConstruction;
import com.tco.misc.OneOptimizer;
import com.tco.misc.NoOptimizer;
import com.tco.misc.OptimizerFactory;

public class TestOptimizerFactory {
    
    @Test 
    @DisplayName("c836890699: Test Get Method")
    public void testGet() {
        OptimizerFactory factory = new OptimizerFactory();
        TourConstruction oneOp = factory.get(100, 0.7);
        TourConstruction noOp = factory.get(400, 0.7);
        assertTrue(oneOp instanceof OneOptimizer);
        assertTrue(noOp instanceof NoOptimizer);
    }

    @Test
    @DisplayName("nolschro-Invalid Optimizer Type")
    public void testInvalidOptimizerType() {
    int invalidPlacesCount = -1; // Invalid count of places
    double response = 0.5;

    TourConstruction optimizer = OptimizerFactory.get(invalidPlacesCount, response);
    assertNotNull(optimizer, "A default optimizer should be returned even for invalid input");
}

    @Test
    @DisplayName("nolschro-Extreme Response Values")
    public void testExtremeResponseValues() {
        int placesCount = 10;

        // Test with an extremely low response value
        TourConstruction lowResponseOptimizer = OptimizerFactory.get(placesCount, -100.0);
        assertNotNull(lowResponseOptimizer, "Optimizer should handle very low response values without error");

        // Test with an extremely high response value
        TourConstruction highResponseOptimizer = OptimizerFactory.get(placesCount, 1000.0);
        assertNotNull(highResponseOptimizer, "Optimizer should handle very high response values without error");
    }    

    @Test
    @DisplayName("kjoshi01-Boundary Condition for Places Count")
    public void testBoundaryConditionForPlacesCount() {
        double response = 0.7;
        TourConstruction boundaryOptimizer = OptimizerFactory.get(200, response);
        assertTrue(boundaryOptimizer instanceof NoOptimizer, "Boundary count should return NoOptimizer");
}


}
