package com.tco.misc;

import com.tco.misc.BadRequestException;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.CosinesCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.VincentyCalculator;

public class CalculatorFactory {

    private Double earthRadius;

    public CalculatorFactory(Double earthRadius) {
        this.earthRadius = earthRadius;
    }

    public DistanceCalculator get(String formula) throws BadRequestException {
        switch (formula) {
            case "haversine":
                return new HaversineCalculator(earthRadius);
            case "vincenty":
                return new VincentyCalculator(earthRadius);
            case "cosines":
                return new CosinesCalculator(earthRadius);
            default:
                throw new BadRequestException();
        }
    }
}
