package com.tco.misc;

import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.misc.CosinesCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.VincentyCalculator;

import com.tco.misc.CalculatorFactory;

import com.tco.requests.DistanceRequest;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.BadRequestException;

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

    private static final Logger log = LoggerFactory.getLogger(TourConstruction.class);

    public Places construct(Places places, double radius, String formula, Double response) throws BadRequestException {
        int N = places.size();
        long[][] distances = new long[N][N];

        if (N == 0) return places;

        CalculatorFactory calculatorFactory = new CalculatorFactory(radius);
        DistanceCalculator calculator = getCalculator(calculatorFactory, formula);

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i != j) {
                    Place fromPlace = convertJsonToPlace(places.get(i));
                    Place toPlace = convertJsonToPlace(places.get(j));
                    if (fromPlace != null && toPlace != null) {
                        distances[i][j] = calculator.between(fromPlace, toPlace, radius);
                    } else {
                        throw new BadRequestException();
                    }
                } else {
                    distances[i][j] = 0;
                }
            }
        }

        return constructTourFromDistances(places, distances);
    }

    private DistanceCalculator getCalculator(CalculatorFactory calculatorFactory, String formula) throws BadRequestException {
        if (formula == null || formula.isEmpty()) {
            return calculatorFactory.get("vincenty");
        }
        return calculatorFactory.get(formula); // Reuse the factory's logic
    }

    private Places constructTourFromDistances(Places places, long[][] distances) {
        int N = places.size();
        int[] tour = new int[N];
        boolean[] visited = new boolean[N];
        int current = 0;
        tour[0] = current;
        visited[current] = true;
        int tourIndex = 1;
    
        for (int i = 1; i < N; i++) {
            int nearest = -1;
            long nearestDistance = Long.MAX_VALUE;
    
            for (int j = 0; j < N; j++) {
                if (!visited[j] && distances[current][j] < nearestDistance) {
                    nearest = j;
                    nearestDistance = distances[current][j];
                }
            }
    
            tour[tourIndex++] = nearest;
            visited[nearest] = true;
            current = nearest;
        }
    
        Places result = new Places();
        for (int i = 0; i < N; i++) {
            
            Place place = convertJsonToPlace(places.get(tour[i]));
            if (place != null) {
                result.add(place);
            }
        }
    
        return result;
    }
    

    public void improve() {
        
    }

    public Place convertJsonToPlace(Object placeObj) {
        if (placeObj instanceof Place) {
            return (Place) placeObj;
        } else if (placeObj instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) placeObj;
            Double latitude = extractDoubleFromMap(map, "latitude");
            Double longitude = extractDoubleFromMap(map, "longitude");

            if (latitude != null && longitude != null) {
                return buildPlaceFromMap(map, latitude, longitude);
            }
        }
        return null;
    }

    private Double extractDoubleFromMap(Map<?, ?> map, String key) {
        if (map.get(key) != null) {
            return Double.valueOf(map.get(key).toString());
        }
        return null;
    }

    private Place buildPlaceFromMap(Map<?, ?> map, Double latitude, Double longitude) {
        Place place = new Place(latitude, longitude);
        setPlaceAttributes(map, place, "name", "streetAddress", "municipality", "region", "country", "postcode");
        return place;
    }

    private void setPlaceAttributes(Map<?, ?> map, Place place, String... attributes) {
        for (String attribute : attributes) {
            if (map.get(attribute) != null) {
                place.put(attribute, map.get(attribute).toString());
            }
        }
    }
}

