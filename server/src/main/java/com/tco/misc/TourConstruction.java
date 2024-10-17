package com.tco.misc;

import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.misc.CosinesCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.VincentyCalculator;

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
    
       if(N == 0){return places;}
     
        CalculatorFactory calculatorFactory = new CalculatorFactory(radius);
        DistanceCalculator calculator;
    
       
        if (formula == null || formula.isEmpty()) {
            calculator = calculatorFactory.get("vincenty");
        } else if (formula.equals("haversine")) {
            calculator = calculatorFactory.get("haversine");
        } else if (formula.equals("cosines")) {
            calculator = calculatorFactory.get("cosines");
        } else if (formula.equals("vincenty")) {
            calculator = calculatorFactory.get("vincenty");
        } else {
            throw new BadRequestException(); 
        }
    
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
            result.add(place);
        }
    
        return result;
    }
    
    

    public void improve() {
        // Improve method to be implemented by subclasses
    }
    
    public Place convertJsonToPlace(Object placeObj) {
        if (placeObj instanceof Place) {

            return (Place) placeObj;
        } else if (placeObj instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) placeObj;
            Double latitude = null;
            Double longitude = null;
    
            if (map.get("latitude") != null) {
                latitude = Double.valueOf(map.get("latitude").toString());
            }
            if (map.get("longitude") != null) {
                longitude = Double.valueOf(map.get("longitude").toString());
            }

            if (latitude != null && longitude != null) {
                Place place = new Place(latitude, longitude);

                if (map.get("name") != null) {
                    place.put("name", map.get("name").toString());
                }
                if (map.get("streetAddress") != null) {
                    place.put("streetAddress", map.get("streetAddress").toString());
                }
                if (map.get("municipality") != null) {
                    place.put("municipality", map.get("municipality").toString());
                }
                if (map.get("region") != null) {
                    place.put("region", map.get("region").toString());
                }
                if (map.get("country") != null) {
                    place.put("country", map.get("country").toString());
                }
                if (map.get("postcode") != null) {
                    place.put("postcode", map.get("postcode").toString());
                }
                return place;
            }
        }
    
        return null;
    }

 }
