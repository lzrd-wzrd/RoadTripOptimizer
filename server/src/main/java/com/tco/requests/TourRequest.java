package com.tco.requests;
import java.io.IOException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tco.request.Distances;
import com.tco.requests.Place;
import com.tco.requests.Places;

import com.tco.requests.Request;
import com.tco.misc.BadRequestException;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.CosinesCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.VincentyCalculator;

public class TourRequest extends Request{
    private Places places;
    private Double earthRadius;
    private String formula;
    private Double response;

    @Override
    public void buildResponse() {

    }
    
}
