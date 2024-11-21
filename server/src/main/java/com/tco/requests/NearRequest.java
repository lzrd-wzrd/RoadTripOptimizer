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

/**
 * The NearRequest class handles requests for finding nearby locations within a specified distance
 * from a given place. It leverages distance calculation algorithms to determine which locations
 * are within the defined radius and returns the results as part of the response.
 * 
 * Features:
 * - Converts a generic place object (Map<String, Object>) into a strongly-typed Place object.
 * - Uses various distance calculation algorithms via the CalculatorFactory (e.g., Vincenty).
 * - Retrieves a list of nearby locations through the GeographicLocations utility.
 * - Calculates the distance between the target location and nearby locations.
 * 
 * Responsibilities:
 * - Validate and process request parameters such as distance, earthRadius, limit, and formula.
 * - Generate a response containing the list of nearby locations and their calculated distances.
 * - Handle errors and exceptions, ensuring robustness in response generation.
 * 
 * Required updates:
 * - Add functionality for credentials validation and selection in future iterations.
 * - Integrate the `GeoLoc` and `Database` modules for enhanced data retrieval and conversions.
 * - Update the request and response schema in the configuration and Microserver layers.
 * 
 * Dependencies:
 * - Logger for debugging and tracing.
 * - GeographicLocations for finding nearby locations.
 * - CalculatorFactory and DistanceCalculator for distance computation.
 * - Distances utility for managing calculated distances.
 * 
 * Future Enhancements:
 * - Implement schema validation for the "near" request type.
 * - Optimize performance for large datasets and high-frequency requests.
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
        if (map != null) {
            Double latitude = map.get("latitude") != null ? Double.valueOf(map.get("latitude").toString()) : null;
            Double longitude = map.get("longitude") != null ? Double.valueOf(map.get("longitude").toString()) : null;
            if (latitude != null && longitude != null) {
                Place convertedPlace = new Place(latitude, longitude);
                // Optionally set other properties if they exist in the map
                if (map.get("name") != null) convertedPlace.put("name", map.get("name").toString());
                return convertedPlace;
            }
        }
        return null;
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
