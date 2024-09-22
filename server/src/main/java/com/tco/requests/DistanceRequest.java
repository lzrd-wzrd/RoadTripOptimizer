package main.java.com.tco.requests;

import java.io.IOException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.GeographicCoordinate;
import com.tco.request.Distances;
import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.requests.Request;
import com.tco.misc.BadRequestException;

import main.java.com.tco.misc.CosinesCalculator;
import main.java.com.tco.misc.HaversineCalculator;
import main.java.com.tco.misc.VincentyCalculator;

public class DistanceRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(DistanceRequest.class);

    private Places places;
    private Double earthRadius;
    private String formula;
    private Distances distances;

    @Override
    public void buildResponse() {
        distances = new Distances();

        //Edge case handling 
        if (!"haversine".equals(formula) && !"vincenty".equals(formula) && !"cosines".equals(formula)) {
            throw new BadRequestException();
        }
        if (places == null || places.isEmpty()) {

            places = new Places();
            distances = new Distances();
            return;
        }


        if (places.size() == 1) {

            distances.add(0 L);
            return;
        }


        log.trace("buildResponse -> {}", this);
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
