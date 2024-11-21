package com.tco.misc;

import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.misc.CalculatorFactory;
import com.tco.misc.BadRequestException;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @class TourConstruction
 * @brief Abstract base class for constructing and optimizing a tour.
 */

public abstract class TourConstruction {

    private static final Logger log = LoggerFactory.getLogger(TourConstruction.class);

    public Places construct(Places places, double radius, String formula, Double response) throws BadRequestException {
        if (places.size() == 0) return places;

        long[][] distances = calculateDistanceMatrix(places, radius, formula);
        return constructTourFromDistances(places, distances);
    }

    private long[][] calculateDistanceMatrix(Places places, double radius, String formula) throws BadRequestException {
        int N = places.size();
        long[][] distances = initializeDistanceMatrix(N);
        DistanceCalculator calculator = getCalculator(new CalculatorFactory(radius), formula);
    
        fillDistanceMatrix(places, distances, calculator, radius);
        return distances;
    }
    
    private long[][] initializeDistanceMatrix(int size) {
        long[][] distances = new long[size][size];
        for (int i = 0; i < size; i++) {
            distances[i][i] = 0; 
        }
        return distances;
    }
    
    private void fillDistanceMatrix(Places places, long[][] distances, DistanceCalculator calculator, double radius) throws BadRequestException {
        int N = places.size();
        for (int i = 0; i < N; i++) {
            addDistanceForPlace(i, places, distances, calculator, radius);
        }
    }

    private void addDistanceForPlace(int i, Places places, long[][] distances, DistanceCalculator calculator, double radius) throws BadRequestException {
        int N = places.size();
        for (int j = 0; j < N; j++) {
            if (i != j) {
                distances[i][j] = calculateDistance(places.get(i), places.get(j), calculator, radius);
            }
        }
    }
    

    private long calculateDistance(Object from, Object to, DistanceCalculator calculator, double radius) throws BadRequestException {
        Place fromPlace = convertJsonToPlace(from);
        Place toPlace = convertJsonToPlace(to);
        if (fromPlace != null && toPlace != null) {
            return calculator.between(fromPlace, toPlace, radius);
        } else {
            throw new BadRequestException();
        }
    }

    private DistanceCalculator getCalculator(CalculatorFactory calculatorFactory, String formula) throws BadRequestException {
        return calculatorFactory.get(formula == null || formula.isEmpty() ? "vincenty" : formula);
    }

    private Places constructTourFromDistances(Places places, long[][] distances) {
        int N = places.size();
        int[] tour = new int[N];
        boolean[] visited = new boolean[N];
        
        initializeTour(tour, visited);
        
        for (int i = 1; i < N; i++) {
            int nearest = findNearestPlace(distances, tour[i - 1], visited);
            tour[i] = nearest;
            visited[nearest] = true;
        }
        
        return buildTourPlaces(places, tour);
    }

    private void initializeTour(int[] tour, boolean[] visited) {
        tour[0] = 0;
        visited[0] = true;
    }

    private int findNearestPlace(long[][] distances, int current, boolean[] visited) {
        int nearest = -1;
        long nearestDistance = Long.MAX_VALUE;

        for (int j = 0; j < distances.length; j++) {
            if (!visited[j] && distances[current][j] < nearestDistance) {
                nearest = j;
                nearestDistance = distances[current][j];
            }
        }
        return nearest;
    }

    private Places buildTourPlaces(Places places, int[] tour) {
        Places result = new Places();
        for (int index : tour) {
            Place place = convertJsonToPlace(places.get(index));
            if (place != null) {
                result.add(place);
            }
        }
        return result;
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

    public void improve(){

    }

}
