package com.study.repositories;

import com.study.models.Location;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LocationRepository {
    private final Map<Long, Location> locationMap = new HashMap<>();
    private Long counter = 1L;
    public Optional<Location> findByCityName(String cityName) {
        return locationMap.values().stream().filter(location -> location.getCity().equals(cityName)).findFirst();
    }
    public Location save(Location location) {
        if(location.getId() == null) {
            location.setId(counter++);
        }
        locationMap.put(location.getId(), location);
        return location;
    }
}
