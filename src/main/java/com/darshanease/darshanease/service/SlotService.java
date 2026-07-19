package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlotService {

    private final SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    // Add Slot
    public Slot addSlot(Slot slot) {
        return slotRepository.save(slot);
    }

    // Get All Slots
    public List<Slot> getAllSlots() {
        return slotRepository.findAll();
    }

    // Get Slot By Id
    public Slot getSlotById(String id) {
        return slotRepository.findById(id).orElse(null);
    }

    // Update Slot
    public Slot updateSlot(String id, Slot updatedSlot) {

        Slot slot = slotRepository.findById(id).orElse(null);

        if (slot == null) {
            return null;
        }

        slot.setTempleId(updatedSlot.getTempleId());
        slot.setSlotTime(updatedSlot.getSlotTime());
        slot.setCapacity(updatedSlot.getCapacity());
        slot.setAvailableSeats(updatedSlot.getAvailableSeats());

        return slotRepository.save(slot);
    }

    // Delete Slot
    public String deleteSlot(String id) {

        slotRepository.deleteById(id);

        return "Slot deleted successfully";
    }
}