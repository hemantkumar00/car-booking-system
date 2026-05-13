package com.study.strategies;

import com.study.models.Vehicle;

public class DayWisePriceStrategy implements PriceStrategy {

    @Override
    public Double calculate(Vehicle vehicle, int bookingDuration) {
        return vehicle.getPrice() * bookingDuration;
    }
}
