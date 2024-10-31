package com.tco.misc;

/**
 * @class Select
 * @brief Provides SQL query methods for retrieving geographical location data from the database.
 *
 * This class contains methods to generate SQL query strings for locating places within
 * specified latitude and longitude ranges (near) and for finding locations by name match (find).
 * Each method returns a SQL SELECT statement string tailored to the given parameters.
 *
 * The `near` method constructs a query for retrieving a limited number of entries
 * within the specified latitude and longitude bounds, sorted by ID.
 * The `find` method constructs a query to retrieve a limited number of entries
 * where the name partially matches the specified string.
 */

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
