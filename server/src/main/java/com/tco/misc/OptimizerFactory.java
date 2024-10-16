package com.tco.misc;

/**
 * @class OptimizerFactory
 * @brief Factory class to return the appropriate optimizer (e.g., NoOptimizer, OneOptimizer).
 * 
 * Depending on the value of `N`, different optimizers are returned. For now, it defaults to `NoOptimizer`.
 *
 * @param N The type of optimizer to use.
 * @param response Optimization response used in constructing the tour.
 * @return A `TourConstruction` object for the specified optimizer.
 */


public class OptimizerFactory {
    
    public static TourConstruction get(int N, Double response){
    return new NoOptimizer();
    }
}
