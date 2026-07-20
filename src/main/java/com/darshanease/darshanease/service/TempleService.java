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

    // Get all temples
    public List<Temple> getAllTemples() {
        return templeRepository.findAll();
    }

    // Search by location
    public List<Temple> searchByLocation(String location) {
        return templeRepository.findByLocationContainingIgnoreCase(location);
    }

    // Search by temple name
    public List<Temple> searchByName(String name) {
        return templeRepository.findByTempleNameContainingIgnoreCase(name);
    }
}