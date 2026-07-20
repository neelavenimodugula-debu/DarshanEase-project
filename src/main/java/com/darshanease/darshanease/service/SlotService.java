package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.repository.SlotRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SlotService {

    private static final Logger log =
            LoggerFactory.getLogger(SlotService.class);

    private final SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    // ================= Add Slot =================

    public Slot addSlot(Slot slot) {

        log.info("Adding new slot");

        Slot savedSlot = slotRepository.save(slot);

        log.info("Slot added successfully: {}", savedSlot.getId());

        return savedSlot;
    }

    // ================= Get All Slots =================

    public List<Slot> getAllSlots() {

        log.info("Fetching all slots");

        return slotRepository.findAll();
    }

    // ================= Get Slot By ID =================

    public Slot getSlotById(String id) {

        log.info("Fetching slot: {}", id);

        return slotRepository.findById(id)
                .orElse(null);
    }

    // ================= Get Slots By Temple =================

    public List<Slot> getSlotsByTemple(String templeId) {

        log.info("Fetching slots for temple: {}", templeId);

        return slotRepository.findByTempleId(templeId);
    }

    // ================= Update Slot =================

    public Slot updateSlot(String id, Slot slot) {

        log.info("Updating slot: {}", id);

        Optional<Slot> optionalSlot = slotRepository.findById(id);

        if (optionalSlot.isEmpty()) {

            log.warn("Slot not found: {}", id);

            throw new RuntimeException("Slot not found");
        }

        Slot existingSlot = optionalSlot.get();

        existingSlot.setTempleId(slot.getTempleId());
        existingSlot.setSlotTime(slot.getSlotTime());
        existingSlot.setCapacity(slot.getCapacity());
        existingSlot.setAvailableSeats(slot.getAvailableSeats());

        Slot updatedSlot = slotRepository.save(existingSlot);

        log.info("Slot updated successfully: {}", updatedSlot.getId());

        return updatedSlot;
    }

    // ================= Delete Slot =================

    public String deleteSlot(String id) {

        log.info("Deleting slot: {}", id);

        Optional<Slot> optionalSlot = slotRepository.findById(id);

        if (optionalSlot.isEmpty()) {

            log.warn("Slot not found: {}", id);

            throw new RuntimeException("Slot not found");
        }

        slotRepository.deleteById(id);

        log.info("Slot deleted successfully");

        return "Slot deleted successfully";
    }
}