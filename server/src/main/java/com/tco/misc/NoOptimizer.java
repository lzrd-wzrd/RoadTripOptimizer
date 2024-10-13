package com.tco.misc;

import com.tco.misc.TourConstruction;
import com.tco.requests.Places;

public class NoOptimizer extends TourConstruction {
    @Override
     public Places construct(Places places, double radius, String formula, Double response){
        return places;
    }
    @Override
    public void improve(){

    }
}
