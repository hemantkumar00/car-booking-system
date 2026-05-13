package com.study.repositories;

import com.study.models.Location;
import com.study.models.Store;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StoreRepository {
    private final Map<Long, Store>  storeMap = new HashMap<>();
    private Long counter = 1L;

    public List<Store> findAllByLocation(Location location) {
        return storeMap.values().stream().filter(store -> store.getLocation().equals(location)).toList();
    }

    public Store save(Store store) {
        if(store.getId() == null) {
            store.setId(counter++);
        }
        storeMap.put(store.getId(), store);
        return store;
    }
}
