    package com.tco.misc;

public interface DistanceCalculator {
  long between(GeographicCoordinate coord1, GeographicCoordinate coord2, double earthRadius);
}

