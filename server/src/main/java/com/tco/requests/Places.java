package com.tco.requests;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.HaversineCalculator;
import java.util.List;
import java.util.ArrayList;


// Benchmark Nearest Neighbor (Python Script)
// Purpose: Create a Python script that measures the time taken to find the nearest neighbor in your Places list.
// Steps:
// Use the time module in Python to measure the start and end times around your find nearest function call.
// Run the benchmark multiple times with different sizes of Places to capture performance at scale.
// Log the average time taken to evaluate efficiency.



public class Places extends ArrayList<Place> {
    public List<Place> findNearbyPlaces(double latitude, double longitude, double radius) {
        List<Place> nearbyPlaces = new ArrayList<>();
        DistanceCalculator distanceCalculator = new HaversineCalculator(3958.8);

        Place searchLocation = new Place(latitude, longitude);

        for (Place place : this) {
            long distance = distanceCalculator.between(searchLocation, place, 3958.8);
            if (distance <= radius) {
                nearbyPlaces.add(place);
            }
        }

        return nearbyPlaces;
    }
    
    
}