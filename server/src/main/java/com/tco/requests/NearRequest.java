package com.tco.requests;
//NearRequest, add build response and conversions, make credentials, fill in credentials, make select, fill in select, make GeoLoc, GeoLoc.near, GeoLoc.Distances, Database, Database.near, Database.find, Database.convert, update config and microserver, add near schema
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.CalculatorFactory;
import com.tco.misc.DistanceCalculator;
import com.tco.request.Distances;
import com.tco.misc.BadRequestException;
import com.tco.misc.GeographicLocations;

import java.util.Map;

// Nolan: Initial implementation of NearRequest to handle nearby location queries.
// Nolan: Uses a "place" object as the origin and calculates distances to find nearby places within a radius.
// Nolan: Relies on GeographicLocations.near for the core query and uses CalculatorFactory for distance calculations.
// Nolan: Currently supports basic functionality but lacks handling for edge cases and complete result data.

/*
 * Nolan: Planned Improvements:
 * 1. Handle edge cases for:
 *    - Longitude and latitude ranges (e.g., -180 to 180, poles).
 *    - Empty or invalid "place" maps.
 * 2. Add schema validation to verify incoming requests have required fields like "distance" and "earthRadius."
 * 3. Ensure complete data in the returned places, matching fields provided by T11's implementation.
 * 4. Optimize distance calculations for performance, especially for large datasets.
 * 5. Write unit tests to cover:
 *    - Invalid or missing "place" fields.
 *    - Very large or very small radii.
 *    - Coordinates at boundary values (e.g., poles, international date line).
 */

public class NearRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(NearRequest.class);

    private Map<String, Object> place; // Use Map<String, Object> temporarily
    private Integer distance;
    private Double earthRadius;
    private String formula;
    private Integer limit;
    private Places places;
    private Distances distances;

    @Override
    public void buildResponse() throws BadRequestException {
        try {
            // Convert `place` from Map<String, Object> to Place object
            Place targetPlace = convertMapToPlace(place);

            if (targetPlace == null || distance == null || earthRadius == null || limit == null) {
                throw new BadRequestException();
            }

            CalculatorFactory factory = new CalculatorFactory(earthRadius);
            DistanceCalculator calculator = factory.get(formula != null ? formula : "vincenty");

            this.places = GeographicLocations.near(targetPlace, distance, earthRadius, formula, limit);

            this.distances = new Distances();
            for (Place nearPlace : places) {
                long calculatedDistance = calculator.between(targetPlace, nearPlace, earthRadius);
                distances.add(calculatedDistance);
            }

            log.trace("buildResponse -> {}", this);
        } catch (Exception e) {
            log.error("An error occurred in NearRequest.buildResponse", e);
        }
    }

    private Place convertMapToPlace(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
    
        Double latitude = extractCoordinate(map, "latitude");
        Double longitude = extractCoordinate(map, "longitude");
    
        if (latitude == null || longitude == null) {
            return null;
        }
    
        Place convertedPlace = new Place(latitude, longitude);
        setOptionalPlaceName(map, convertedPlace);
        return convertedPlace;
    }
    
    private Double extractCoordinate(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value != null) {
            try {
                return Double.valueOf(value.toString());
            } catch (NumberFormatException e) {
                log.warn("Invalid coordinate value for key {}: {}", key, value);
            }
        }
        return null;
    }
    
    private void setOptionalPlaceName(Map<String, Object> map, Place place) {
        Object name = map.get("name");
        if (name != null) {
            place.put("name", name.toString());
        }
    }

    // Getters and setters for testing and deserialization
    public Map<String, Object> getPlace() {
        return place;
    }

    public void setPlace(Map<String, Object> place) {
        this.place = place;
    }

    public Integer getDistance() {
        return distance;
    }

    public void setDistance(Integer distance) {
        this.distance = distance;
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

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Places getPlaces() {
        return places;
    }

    public Distances getDistances() {
        return distances;
    }
}
