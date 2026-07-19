package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.Temple;
import com.darshanease.darshanease.service.TempleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/temples")
public class TempleController {

    private final TempleService templeService;

    public TempleController(TempleService templeService) {
        this.templeService = templeService;
    }

    // Search by Location
    @GetMapping("/search/location")
    public List<Temple> searchByLocation(@RequestParam String location) {
        return templeService.searchByLocation(location);
    }

    // Search by Temple Name
    @GetMapping("/search/name")
    public List<Temple> searchByName(@RequestParam String name) {
        return templeService.searchByName(name);
    }

}