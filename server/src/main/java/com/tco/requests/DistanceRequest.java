package main.java.com.tco.requests;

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

        if (places == null || places.isEmpty()) {
            places = new Places();
            distances = new Distances();
            return;
        }
        if (places.size() == 1) {
            distances.add(0L);
            return;
        }
        DistanceCalculator calc = null;

        // If formula is null, default to "vincenty"
        if (formula == null) {
            formula = "vincenty";
        }

        switch (formula) {
            case "haversine":
                calc = new HaversineCalculator(earthRadius);
                break;
            case "vincenty":
                calc = new VincentyCalculator(earthRadius);
                break;
            case "cosines":
                calc = new CosinesCalculator(earthRadius);
                break;
            default:
                throw new BadRequestException();
        }
        for (int i = 0; i < places.size(); i++) {
            Object fromPlaceObj = places.get(i);
            Object toPlaceObj = places.get((i + 1) % places.size());

            // Check if the objects are of type LinkedTreeMap and convert them to Place
            Place fromPlace = convertToPlace(fromPlaceObj);
            Place toPlace = convertToPlace(toPlaceObj);

            long distance = calc.between(fromPlace, toPlace, earthRadius);
            distances.add(Long.valueOf(distance));
        }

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
