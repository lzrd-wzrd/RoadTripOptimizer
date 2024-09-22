package com.tco.misc;
import static java.lang.Math.toRadians;
public class TestVincentyCalculator {

    class Geo implements GeographicCoordinate{
        Double degreesLatitude;
        Double degreeLongitude;
        public Geo(Double lat, Double lon){
            this.degreesLatitude = lat;
            this.degreeLongitude = lon;
        }
        public Double latRadians(){return toRadians(degreesLatitude);}
        public Double lonRadians(){return toRadians(degreeLongitude);}

    }

}
