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

    // Add Temple
    public Temple addTemple(Temple temple) {
        return templeRepository.save(temple);
    }

    // Get all temples
    public List<Temple> getAllTemples() {
        return templeRepository.findAll();
    }

    // Get temple by id
    public Temple getTempleById(String id) {
        return templeRepository.findById(id).orElse(null);
    }

    // Search by location
    public List<Temple> searchByLocation(String location) {
        return templeRepository.findByLocationContainingIgnoreCase(location);
    }

    // Search by temple name
    public List<Temple> searchByName(String name) {
        return templeRepository.findByTempleNameContainingIgnoreCase(name);
    }

    // Update temple
    public Temple updateTemple(String id, Temple temple) {

        Temple existingTemple = templeRepository.findById(id).orElse(null);

        if (existingTemple == null) {
            return null;
        }

        existingTemple.setTempleName(temple.getTempleName());
        existingTemple.setLocation(temple.getLocation());
        existingTemple.setDescription(temple.getDescription());
        existingTemple.setOpeningTime(temple.getOpeningTime());
        existingTemple.setClosingTime(temple.getClosingTime());

        return templeRepository.save(existingTemple);
    }

    // Delete temple
    public String deleteTemple(String id) {

        if (!templeRepository.existsById(id)) {
            return "Temple not found";
        }

        templeRepository.deleteById(id);

        return "Temple deleted successfully";
    }
}