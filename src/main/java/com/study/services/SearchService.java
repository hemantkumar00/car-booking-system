package com.study.services;

import com.study.models.*;
import com.study.repositories.LocationRepository;

import java.util.List;

public class SearchService {
    private final LocationRepository locationRepository;
    public SearchService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }
    public List<Store> searchCarByLocation(String cityName) {
        Location location = locationRepository.findByCityName(cityName).orElseThrow(() -> new RuntimeException("We want but currently we are not supporting this location"));
        List<Store> stores = location.getStores();
        if(stores == null || stores.isEmpty()) {
            throw new RuntimeException("We want but currently we are not supporting this location");
        }
        return stores.stream().filter(store -> store.getStatus() == StoreStatus.OPEN)
                .map(store -> {
                    List<Vehicle> vehicles = store.getVehicles().stream().filter(vehicle -> vehicle.getVehicleStatus() == VehicleStatus.AVAILABLE).toList();
                    store.setVehicles(vehicles);

                    Store newStore = new Store();
                    newStore.setName(store.getName());
                    newStore.setVehicles(vehicles);
                    return newStore;
                })
                .filter(store -> !store.getVehicles().isEmpty()).toList();
    }
}
