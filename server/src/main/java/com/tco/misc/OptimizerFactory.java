package com.tco.misc;

public class OptimizerFactory {
    
    public TourConstruction get(int N, Double response){
    return new NoOptimizer();
    }
}
