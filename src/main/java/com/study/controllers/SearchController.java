package com.study.controllers;

import com.study.dtos.*;
import com.study.models.Store;
import com.study.models.Vehicle;
import com.study.services.SearchService;

import java.util.ArrayList;
import java.util.List;

public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    public SearchResponseDto searchCarByLocation(SearchRequestDto requestDto){
        SearchResponseDto searchResponseDto = new SearchResponseDto();
        try {
            List<Store> stores = searchService.searchCarByLocation(requestDto.getCityName());
            searchResponseDto.setStores(fromStoreToStoreDto(stores));
            searchResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
            searchResponseDto.setMessage("Search completed successfully");
        } catch (Exception e) {
            searchResponseDto.setResponseStatus(ResponseStatus.FAILURE);
            searchResponseDto.setMessage(e.getMessage());
        }
        return searchResponseDto;
    }

    private List<StoreDto> fromStoreToStoreDto(List<Store> stores) {
        List<StoreDto> storeDtoList = new ArrayList<>();
        for (Store store : stores) {
            List<VehicleDto> vehicleDtoList = fromVehicleToVehicleDto(store.getVehicles());
            StoreDto storeDto = new StoreDto();
            storeDto.setName(store.getName());
            storeDto.setVehicles(vehicleDtoList);
            storeDtoList.add(storeDto);
        }
        return storeDtoList;
    }

    private List<VehicleDto> fromVehicleToVehicleDto(List<Vehicle> vehicles) {
        List<VehicleDto> vehicleDtoList = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            VehicleDto vehicleDto = new VehicleDto();
            vehicleDto.setVehicleType(vehicle.getVehicleType());
            vehicleDto.setRegistrationNo(vehicle.getRegistrationNumber());
            vehicleDtoList.add(vehicleDto);
        }
        return vehicleDtoList;
    }
}
