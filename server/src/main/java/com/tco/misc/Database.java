package com.tco.misc;

import com.tco.requests.Place;
import com.tco.requests.Places;
import java.sql.*;

public class Database {

    public static Places near(double minLat, double maxLat, double minLon, double maxLon) throws Exception {
        String sql = "SELECT id, name, latitude, longitude FROM world " +
                     "WHERE latitude BETWEEN " + minLat + " AND " + maxLat +
                     " AND longitude BETWEEN " + minLon + " AND " + maxLon + ";";
    
        try (
            Connection conn = DriverManager.getConnection(Credentials.url(), Credentials.USER, Credentials.PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            return convertResultSetToPlaces(rs);
        }
    }
    

    public static Places find(String match, int limit) throws Exception {
        String sql = Select.find(match, limit);

        try (
            Connection conn = DriverManager.getConnection(Credentials.url(), Credentials.USER, Credentials.PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            return convertResultSetToPlaces(rs);
        }
    }

    private static Places convertResultSetToPlaces(ResultSet rs) throws SQLException {
        Places places = new Places();
        while (rs.next()) {
            double latitude = rs.getDouble("latitude");
            double longitude = rs.getDouble("longitude");
            Place place = new Place(latitude, longitude);
            
            // Populate only id and name
            place.put("id", rs.getString("id"));
            place.put("name", rs.getString("name"));
            
            places.add(place);
        }
        return places;
    }
    
}
