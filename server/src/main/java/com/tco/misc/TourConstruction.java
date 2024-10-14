package com.tco.misc;
import com.tco.requests.Places;

/**
 * @class TourConstruction
 * @brief Abstract base class for constructing and optimizing a tour.
 * 
 * The `construct` method creates a tour based on the provided places, radius, and formula.
 * The `improve` method is intended to optimize the tour. Subclasses should override these methods.
 *
 * @param places List of places in the tour.
 * @param radius Radius of the Earth for distance calculation.
 * @param formula The distance calculation formula (e.g., Haversine).
 * @param response Value that could represent optimization result (optional).
 * @return The constructed list of places.
 */


public abstract class TourConstruction {

    public Places construct(Places places, double radius, String formula, Double response){
        return places;
    }
    public void improve(){

    }
}
