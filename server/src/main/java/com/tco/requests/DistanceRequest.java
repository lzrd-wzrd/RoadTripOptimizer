package com.tco.requests;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.request.Distances;
import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.requests.Request;
import com.tco.misc.BadRequestException;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.CalculatorFactory;

 /**
     * Builds the response for the DistanceRequest by calculating the distances between
     * consecutive places in the `places` list, taking into account the specified distance
     * calculation formula and Earth radius.
     * 
     * Process:
     * 1. Validates the `places` list to ensure it is not null or empty.
     *    - If `places` is invalid, initializes empty `places` and `distances` objects and exits.
     * 2. Handles the special case where there is only one place:
     *    - Adds a distance of 0 to the `distances` list.
     * 3. Initializes a distance calculator based on the specified formula (default is "vincenty").
     * 4. Calculates distances between each pair of consecutive places, looping back to the
     *    first place to close the loop.
     * 
     * Dependencies:
     * - Uses `CalculatorFactory` to obtain a `DistanceCalculator` for the chosen formula.
     * - Relies on helper methods (`convertToPlace` and `isValidPlaces`) to validate input and
     *   convert objects to `Place`.
     * 
     * Exceptions:
     * - Throws `BadRequestException` if the request parameters are invalid.
     * 
     * Logging:
     * - Logs a trace message upon successfully building the response.
     * 
     * Future Improvements:
     * - Optimize for larger datasets to reduce computational overhead.
     * - Add support for parallel computation of distances if the `places` list is large.
     * 
     *  BadRequestException if the request parameters are invalid.
     */

public class DistanceRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(DistanceRequest.class);

    private Places places;
    private Double earthRadius;
    private String formula;
    private Distances distances;

    @Override
    public void buildResponse() throws BadRequestException {
        distances = new Distances();

        if (!isValidPlaces()) {
            places = new Places();
            distances = new Distances();
            return;
        }
        if (places.size() == 1) {
            distances.add(0L);
            return;
        }

        CalculatorFactory factory = new CalculatorFactory(earthRadius);
        DistanceCalculator calc = factory.get(formula != null ? formula : "vincenty");
        calculateDistances(calc);

        log.trace("buildResponse -> {}", this);
    }

    private Place convertToPlace(Object placeObj) {
        if (placeObj instanceof Place) {
            return (Place) placeObj;
        } else if (placeObj instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) placeObj;
            Double latitude = Double.valueOf(map.get("latitude").toString());
            Double longitude = Double.valueOf(map.get("longitude").toString());
            return new Place(latitude, longitude);
        }
        return null;
    }

    private boolean isValidPlaces() {
        return places != null && !places.isEmpty();
    }

    private void calculateDistances(DistanceCalculator calc) {
        for (int i = 0; i < places.size(); i++) {
            Place fromPlace = convertToPlace(places.get(i));
            Place toPlace = convertToPlace(places.get((i + 1) % places.size()));

            long distance = calc.between(fromPlace, toPlace, earthRadius);
            distances.add(Long.valueOf(distance));
        }
    }

    // Getters and setters for testing purposes
    public Places getPlaces() {
        return places;
    }

    public void setPlaces(Places places) {
        this.places = places;
    }

    public Double getEarthRadius() {
        return earthRadius;
    }

    public void setEarthRadius(Double earthRadius) {
        this.earthRadius = earthRadius;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public Distances getDistances() {
        return distances;
    }

    public void setDistances(Distances distances) {
        this.distances = distances;
    }
}
