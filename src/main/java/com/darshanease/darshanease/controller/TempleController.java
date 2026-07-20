package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.Temple;
import com.darshanease.darshanease.service.TempleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/temples")
public class TempleController {

    private final TempleService templeService;

    public TempleController(TempleService templeService) {
        this.templeService = templeService;
    }

    // Add Temple
    @PostMapping
    public Temple addTemple(@Valid @RequestBody Temple temple) {
        return templeService.addTemple(temple);
    }

    // Get All Temples
    @GetMapping
    public List<Temple> getAllTemples() {
        return templeService.getAllTemples();
    }

    // Get Temple By ID
    @GetMapping("/{id}")
    public Temple getTempleById(@PathVariable String id) {
        return templeService.getTempleById(id);
    }

    // Search By Location
    @GetMapping("/search/location")
    public List<Temple> searchByLocation(@RequestParam String location) {
        return templeService.searchByLocation(location);
    }

    // Search By Name
    @GetMapping("/search/name")
    public List<Temple> searchByName(@RequestParam String name) {
        return templeService.searchByName(name);
    }

    // Update Temple
    @PutMapping("/{id}")
    public Temple updateTemple(
            @PathVariable String id,
            @Valid @RequestBody Temple temple) {

        return templeService.updateTemple(id, temple);
    }

    // Delete Temple
    @DeleteMapping("/{id}")
    public String deleteTemple(@PathVariable String id) {
        return templeService.deleteTemple(id);
    }
}