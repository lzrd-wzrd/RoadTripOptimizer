package com.tco.misc;

public class Select {

    public static String near(double minLat, double maxLat, double minLon, double maxLon, int limit) {
        return "SELECT id, name, latitude, longitude FROM world " +
               "WHERE latitude BETWEEN " + minLat + " AND " + maxLat +
               " AND longitude BETWEEN " + minLon + " AND " + maxLon +
               " ORDER BY id ASC " +
               " LIMIT " + limit + ";";
    }

    public static String find(String match, int limit) {
        return "SELECT id, name, latitude, longitude, altitude, type, municipality FROM world " +
               "WHERE name LIKE '%" + match + "%' " +
               "LIMIT " + limit + ";";
    }
}
