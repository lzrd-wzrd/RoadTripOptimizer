package com.tco.misc;

public class OptimizerFactory {
    
    public static TourConstruction get(int N, Double response){
    return new NoOptimizer();
    }
}
