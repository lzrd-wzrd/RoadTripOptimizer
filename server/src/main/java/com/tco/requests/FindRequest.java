package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.misc.GeographicLocations;
import com.tco.misc.BadRequestException;

import java.util.Map;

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
