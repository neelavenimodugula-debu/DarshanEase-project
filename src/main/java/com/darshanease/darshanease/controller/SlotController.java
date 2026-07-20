package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.service.SlotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/slots")
@Tag(name = "Slot APIs", description = "Temple Slot Management APIs")
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @Operation(summary = "Add Slot")
    @PostMapping
    public Slot addSlot(@Valid @RequestBody Slot slot) {
        return slotService.addSlot(slot);
    }

    @Operation(summary = "Get All Slots")
    @GetMapping
    public List<Slot> getAllSlots() {
        return slotService.getAllSlots();
    }

    @Operation(summary = "Get Slots By Temple")
    @GetMapping("/temple/{templeId}")
    public List<Slot> getSlotsByTemple(@PathVariable String templeId) {
        return slotService.getSlotsByTemple(templeId);
    }

    @Operation(summary = "Update Slot")
    @PutMapping("/{id}")
    public Slot updateSlot(@PathVariable String id,
                           @Valid @RequestBody Slot slot) {
        return slotService.updateSlot(id, slot);
    }

    @Operation(summary = "Delete Slot")
    @DeleteMapping("/{id}")
    public String deleteSlot(@PathVariable String id) {
        return slotService.deleteSlot(id);
    }
}