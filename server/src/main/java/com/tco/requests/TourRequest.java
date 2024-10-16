package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.BadRequestException;
import com.tco.misc.OptimizerFactory;
import com.tco.misc.TourConstruction;

public class TourRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(TourRequest.class);

    private Places places;
    private Double earthRadius;
    private String formula;
    private Double response;

    @Override
    public void buildResponse() throws BadRequestException {
        int N = places.size();
        TourConstruction optimizer = OptimizerFactory.get(N, response);
        this.places = optimizer.construct(places, earthRadius, formula, response);
        log.trace("buildResponse -> {}", this);
}

    // Helper method to validate the places list
    private boolean isValidPlaces() {
        return places != null && !places.isEmpty();
    }

    // Getters and setters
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
    public Double getResponse() {
        return response;
    }

    public void setResponse(Double response) {
        this.response = response;
    }
}