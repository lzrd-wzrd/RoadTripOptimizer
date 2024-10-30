package com.tco.requests;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.HaversineCalculator;
import java.util.List;
import java.util.ArrayList;

public class Places extends ArrayList<Place> {

    package com.tco.requests;

    import com.tco.misc.DistanceCalculator;
    import com.tco.misc.HaversineCalculator;
    import java.util.List;
    import java.util.ArrayList;
    
    public class Places extends ArrayList<Place> {
    
        
        public List<Place> findNearbyPlaces(double latitude, double longitude, double radius) {
            List<Place> nearbyPlaces = new ArrayList<>();
            DistanceCalculator distanceCalculator = new HaversineCalculator(3958.8); 
            Place searchLocation = new Place(latitude, longitude);
    
            for (Place place : this) {
                long distance = distanceCalculator.between(searchLocation, place, 3958.8); // Using Earth radius in miles
                if (distance <= radius) {
                    nearbyPlaces.add(place);
                }
            }
            return nearbyPlaces;
        }
    }
    
    
}