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
    @DisplayName("Test Get Method")
    public void testGet() {
        OptimizerFactory factory = new OptimizerFactory();
        TourConstruction oneOp = factory.get(100, 0.7);
        TourConstruction noOp = factory.get(400, 0.7);
        assertTrue(oneOp instanceof OneOptimizer);
        assertTrue(noOp instanceof NoOptimizer);
    }

    @Test
    @DisplayName("nolschro-Test Boundary Between NoOptimizer and OneOptimizer")
    public void testBoundaryOptimizerSelection() {
    OptimizerFactory factory = new OptimizerFactory();
    
    TourConstruction oneOp = factory.get(100, 0.7);
    assertTrue(oneOp instanceof OneOptimizer);
    
    TourConstruction noOp = factory.get(101, 0.7);
    assertTrue(noOp instanceof NoOptimizer);
}

}
