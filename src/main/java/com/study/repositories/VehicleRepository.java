package com.study.repositories;

import com.study.models.Vehicle;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class VehicleRepository {
    private final Map<Long, Vehicle> vehicles = new HashMap<Long, Vehicle>();
    private Long counter = 1L;
    public Optional<Vehicle> findByRegistrationNumber(String registrationNumber) {
        return vehicles.values().stream().filter(v -> v.getRegistrationNumber().equals(registrationNumber)).findFirst();
    }

    public Vehicle save(Vehicle vehicle) {
        if(vehicle.getId() == null) {
            vehicle.setId(counter++);
        }
        vehicles.put(vehicle.getId(), vehicle);
        return vehicle;
    }
}
