package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.GeographicLocations;
import com.tco.misc.BadRequestException;

import java.util.Map;

// Nolan: Initial implementation of FindRequest to handle search queries.
// Nolan: Currently, the class takes a "match" string to search for places and a "limit" to restrict results.
// Nolan: Retrieves matching places using GeographicLocations.find and counts the total matches.
// Nolan: Outputs include the list of places and the number of matches found (found).
// Nolan: This implementation works but needs improvement in edge case handling and output formatting.

/*
 * Nolan: Planned Improvements:
 * 1. Ensure the "limit" is respected (e.g., fix the issue where 6 places are returned instead of 5).
 * 2. Add support for returning additional place details such as county and state.
 * 3. Validate inputs to ensure "match" and "limit" are not null or invalid.
 * 4. Write unit tests for edge cases, including:
 *    - Empty or null "match" values.
 *    - Invalid limits (e.g., negative values or zero).
 * 5. Optimize the GeographicLocations.find method to improve performance for large datasets.
 */


public class FindRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(FindRequest.class);

    private String match;
    private Integer limit;
    private Integer found;
    private Places places;

    @Override
    public void buildResponse() throws BadRequestException {
        try {
            if (match == null || limit == null) {
                throw new BadRequestException();
            }

            // Use the find method from GeographicLocations to get matching places
            this.places = GeographicLocations.find(match, limit);

            // Get the count of all matching places (found)
            this.found = GeographicLocations.found(match);

            log.trace("buildResponse -> {}", this);
        } catch (Exception e) {
            log.error("An error occurred in FindRequest.buildResponse", e);
        }
    }

    // Convert map to FindRequest object if needed
    private void convertMapToFindRequest(Map<String, Object> map) {
        if (map != null) {
            this.match = map.get("match") != null ? map.get("match").toString() : null;
            this.limit = map.get("limit") != null ? Integer.valueOf(map.get("limit").toString()) : null;
        }
    }

    // Getters and setters for testing and deserialization
    public String getMatch() {
        return match;
    }

    public void setMatch(String match) {
        this.match = match;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Integer getFound() {
        return found;
    }

    public Places getPlaces() {
        return places;
    }
}
