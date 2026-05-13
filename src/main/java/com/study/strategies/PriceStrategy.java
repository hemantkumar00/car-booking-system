package com.study.strategies;

import com.study.models.Vehicle;

public interface PriceStrategy {

    Double calculate(Vehicle vehicle, int bookingDuration);
}
