package com.study.strategies;

import com.study.models.Vehicle;

public class HourWisePriceStrategy implements PriceStrategy {
    @Override
    public Double calculate(Vehicle vehicle, int bookingDuration) {
        return vehicle.getPrice() * bookingDuration / 24;
    }
}
