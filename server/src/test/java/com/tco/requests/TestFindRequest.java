package com.tco.requests;

import java.util.*;
import java.lang.reflect.Method;
import java.lang.reflect.*;
import java.lang.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.tco.misc.BadRequestException;
import com.tco.request.Distances;
import com.tco.requests.DistanceRequest;

public class TestFindRequest {

    private FindRequest findRequest;
    private String match;
    private Integer limit;
    private final Double earthRadius = 6371.0;  

    @BeforeEach
    public void setUp() {
        findRequest = new FindRequest();
        match = "Denver";
        limit = 1;
    }

    @Test
    @DisplayName("c836890699 - buildResponse: finds correct places")
    public void findsCorrectPlaces() throws Exception {
        findRequest.setMatch(match);
        findRequest.setLimit(limit);
        findRequest.buildResponse();

        Places actualPlaces = findRequest.getPlaces();
        Places expectedPlaces = new Places();
        Place expPlace = new Place(39.727500915527344, -104.99099731445312);
        expPlace.put("id", "CO35");
        expPlace.put("name", "Denver Health Heliport");
        expectedPlaces.add(expPlace);
        assertEquals(expectedPlaces, actualPlaces);
    }
 @Test
 @DisplayName("Kjoshi01 - buildResponse: Valid match and limit returns places")
 public void testValidMatchAndLimit() throws Exception {
     findRequest.setMatch("Denver");
     findRequest.setLimit(1);
     findRequest.buildResponse();
     assertTrue(findRequest.getPlaces() != null && findRequest.getPlaces().size() == 1, 
        "Places should not be null and should contain exactly 1 place.");
}


}
