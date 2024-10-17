package com.tco.misc;

import com.tco.misc.TourConstruction;
import com.tco.requests.Places;
import com.tco.misc.BadRequestException;

/**
 * @class NoOptimizer
 * @brief A basic optimizer that does not modify the tour.
 * 
 * The `construct` method returns the places as they are, without performing any optimization.
 * The `improve` method is left as a placeholder and does not alter the tour.
 *
 * @param places The list of places to return unchanged.
 * @param radius The radius for distance calculation.
 * @param formula The distance calculation formula.
 * @param response Optional response parameter for optimization.
 * @return The unchanged list of places.
 */


public class NoOptimizer extends TourConstruction {
    @Override
     public Places construct(Places places, double radius, String formula, Double response) throws BadRequestException{
        return places;
    }
    @Override
    public void improve(){

    }
}
