package com.tco.requests;

import java.io.IOException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.request.Distances;
import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.requests.Request;
import com.tco.misc.BadRequestException;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.CosinesCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.VincentyCalculator;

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

        DistanceCalculator calc = getDistanceCalculator(formula != null ? formula : "vincenty");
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

    private DistanceCalculator getDistanceCalculator(String formula) throws BadRequestException {
        switch (formula) {
            case "haversine":
                return new HaversineCalculator(earthRadius);
            case "vincenty":
                return new VincentyCalculator(earthRadius);
            case "cosines":
                return new CosinesCalculator(earthRadius);
            default:
                throw new BadRequestException();
        }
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
