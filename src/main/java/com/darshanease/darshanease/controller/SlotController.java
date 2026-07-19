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
@Tag(
        name = "Slot APIs",
        description = "Temple Slot Management APIs"
)
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    // ================= Add Slot =================

    @Operation(summary = "Add New Slot")
    @PostMapping
    public Slot addSlot(@Valid @RequestBody Slot slot) {

        return slotService.addSlot(slot);
    }

    // ================= Get All Slots =================

    @Operation(summary = "Get All Slots")
    @GetMapping
    public List<Slot> getAllSlots() {

        return slotService.getAllSlots();
    }

    // ================= Update Slot =================

    @Operation(summary = "Update Slot")
    @PutMapping("/{id}")
    public Slot updateSlot(
            @PathVariable String id,
            @Valid @RequestBody Slot slot) {

        return slotService.updateSlot(id, slot);
    }

    // ================= Delete Slot =================

    @Operation(summary = "Delete Slot")
    @DeleteMapping("/{id}")
    public String deleteSlot(@PathVariable String id) {

        return slotService.deleteSlot(id);
    }
}