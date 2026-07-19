package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Temple;
import com.darshanease.darshanease.repository.TempleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TempleService {

    private final TempleRepository templeRepository;

    public TempleService(TempleRepository templeRepository) {
        this.templeRepository = templeRepository;
    }

    // Search by Location
    public List<Temple> searchByLocation(String location) {
        return templeRepository.findByLocation(location);
    }

    // Search by Temple Name
    public List<Temple> searchByName(String templeName) {
        return templeRepository.findByTempleNameContainingIgnoreCase(templeName);
    }

}