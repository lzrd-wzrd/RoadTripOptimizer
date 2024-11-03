package com.tco.misc;

import com.tco.requests.Place;
import com.tco.requests.Places;
import com.tco.request.Distances;

public class GeographicLocations {

    public static Places near(Place centerPlace, Integer distance, Double earthRadius, String formula, Integer limit) throws Exception {
        // Convert Place coordinates to radians for bounding box calculation
        double lat = centerPlace.latRadians();
        double lon = centerPlace.lonRadians();
    
        // Calculate bounding box range
        double latRange = distance / earthRadius * (180 / Math.PI); // Convert to degrees
        double lonRange = distance / (earthRadius * Math.cos(lat)) * (180 / Math.PI); // Convert to degrees
    
        double minLat = centerPlace.getLatitude() - latRange;
        double maxLat = centerPlace.getLatitude() + latRange;
        double minLon = centerPlace.getLongitude() - lonRange;
        double maxLon = centerPlace.getLongitude() + lonRange;
    
        // Retrieve all places within the bounding box
        Places allPlaces = Database.near(minLat, maxLat, minLon, maxLon);
    
        // Initialize distance calculator
        CalculatorFactory factory = new CalculatorFactory(earthRadius);
        DistanceCalculator calculator = factory.get(formula != null ? formula : "vincenty");
    
        // Calculate distances from the center place
        allPlaces.forEach(place -> {
            long distanceToCenter = calculator.between(centerPlace, place, earthRadius);
            place.put("distanceToCenter", String.valueOf(distanceToCenter)); // Store the distance temporarily
        });
    
        // Sort places by the calculated distance
        allPlaces.sort((place1, place2) -> {
            long dist1 = Long.parseLong(place1.get("distanceToCenter"));
            long dist2 = Long.parseLong(place2.get("distanceToCenter"));
            return Long.compare(dist1, dist2);
        });
    
        // Limit the results to the specified limit
        Places closestPlaces = new Places();
        for (int i = 0; i < Math.min(limit, allPlaces.size()); i++) {
            closestPlaces.add(allPlaces.get(i));
        }
    
        // Remove the temporary distance field
        closestPlaces.forEach(place -> place.remove("distanceToCenter"));
    
        return closestPlaces;
    }
    

    public static Distances distances(Place place, Places places, Double earthRadius, String formula) throws BadRequestException {
        CalculatorFactory factory = new CalculatorFactory(earthRadius);
        DistanceCalculator calculator = factory.get(formula != null ? formula : "vincenty");

        Distances distances = new Distances();
        for (Place otherPlace : places) {
            distances.add(calculator.between(place, otherPlace, earthRadius));
        }
        return distances;
    }
}
