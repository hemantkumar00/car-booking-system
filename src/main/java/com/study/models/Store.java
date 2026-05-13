package com.study.models;

import com.study.strategies.PriceStrategy;

import java.util.List;

public class Store extends BaseModel {
    private String name;
    private List<Vehicle> vehicles;
    private StoreStatus status;
    private PriceStrategy priceStrategy;
    private Double prePaidPercentage;
    private Location location;

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public StoreStatus getStatus() {
        return status;
    }

    public void setStatus(StoreStatus status) {
        this.status = status;
    }

    public PriceStrategy getPriceStrategy() {
        return priceStrategy;
    }

    // Setter injection for PriceStrategy
    public void setPriceStrategy(PriceStrategy priceStrategy) {
        this.priceStrategy = priceStrategy;
    }

    public Double getPrePaidPercentage() {
        return prePaidPercentage;
    }

    public void setPrePaidPercentage(Double prePaidPercentage) {
        this.prePaidPercentage = prePaidPercentage;
    }
}
