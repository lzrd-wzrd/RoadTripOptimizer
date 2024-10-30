package com.tco.requests;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.HaversineCalculator;
import java.util.List;
import java.util.ArrayList;

public class Places extends ArrayList<Place> {

     public List<Place> findNearbyPlaces(double latitude, double longitude, double radius) {
        List<Place> nearbyPlaces = new ArrayList<>();
        DistanceCalculator distanceCalculator = new HaversineCalculator();

        for (Place place : this) {
            double distance = distanceCalculator.calculate(latitude, longitude, place.getLatitude(), place.getLongitude());
            if (distance <= radius) {
                nearbyPlaces.add(place);
            }
        }
        return nearbyPlaces;
    }
    
}