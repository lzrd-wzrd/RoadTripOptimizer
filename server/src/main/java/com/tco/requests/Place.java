package com.tco.requests;
import com.tco.misc.GeographicCoordinate;
import java.util.HashMap;

public class Place extends HashMap<String, String> implements GeographicCoordinate {

    private Double latitude;
    private Double longitude;

    public Place(Double latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;

        this.put("latitude", String.valueOf(latitude));
        this.put("longitude", String.valueOf(longitude));
    }

    @Override
    public Double latRadians() {
        // Convert latitude to radians
        return Math.toRadians(latitude);
    }

    @Override
    public Double lonRadians() {
        // Convert longitude to radians
        return Math.toRadians(longitude);
    }
    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }
}
