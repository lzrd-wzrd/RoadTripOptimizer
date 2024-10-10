package com.tco.misc;

public interface TourConstruction {
    Places construct(Places places, double radius, String formula, Double response);
    void improve();
}
