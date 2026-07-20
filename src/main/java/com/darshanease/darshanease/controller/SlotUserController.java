package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.service.SlotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/slots")
public class SlotUserController {

    private final SlotService slotService;

    public SlotUserController(SlotService slotService) {
        this.slotService = slotService;
    }

    @GetMapping
    public List<Slot> getAllSlots() {
        return slotService.getAllSlots();
    }

    @GetMapping("/temple/{templeId}")
    public List<Slot> getSlotsByTemple(@PathVariable String templeId) {
        return slotService.getSlotsByTemple(templeId);
    }
}