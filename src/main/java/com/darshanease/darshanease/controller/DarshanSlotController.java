package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.DarshanSlot;
import com.darshanease.darshanease.repository.DarshanSlotRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/slots")
public class DarshanSlotController {

    private final DarshanSlotRepository darshanSlotRepository;

    public DarshanSlotController(DarshanSlotRepository darshanSlotRepository) {
        this.darshanSlotRepository = darshanSlotRepository;
    }


    // Add Darshan Slot
    @PostMapping
    public DarshanSlot addSlot(@RequestBody DarshanSlot slot) {
        return darshanSlotRepository.save(slot);
    }


    // Get All Slots
    @GetMapping
    public List<DarshanSlot> getAllSlots() {
        return darshanSlotRepository.findAll();
    }


    // Get Slot By ID
    @GetMapping("/{id}")
    public DarshanSlot getSlotById(@PathVariable String id) {
        return darshanSlotRepository.findById(id).orElse(null);
    }
}