package com.tco.misc;
import com.tco.requests.Places;

public interface TourConstruction {
    Places construct(Places places, double radius, String formula, Double response);
    void improve();
}
