package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.repository.SlotRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SlotServiceTest {

    @Mock
    private SlotRepository slotRepository;

    @InjectMocks
    private SlotService slotService;

    private Slot slot;

    @BeforeEach
    void setUp() {

        slot = new Slot();
        slot.setId("1");
        slot.setTempleId("Temple001");
        slot.setSlotTime("08:00 AM");
        slot.setCapacity(100);
        slot.setAvailableSeats(100);
    }

    // ================= Add Slot =================

    @Test
    void addSlot_ShouldSaveSuccessfully() {

        when(slotRepository.save(any(Slot.class)))
                .thenReturn(slot);

        Slot result = slotService.addSlot(slot);

        assertNotNull(result);
        assertEquals("Temple001", result.getTempleId());

        verify(slotRepository, times(1)).save(any(Slot.class));
    }

    // ================= Get All Slots =================

    @Test
    void getAllSlots_ShouldReturnList() {

        when(slotRepository.findAll())
                .thenReturn(Arrays.asList(slot));

        assertEquals(1, slotService.getAllSlots().size());

        verify(slotRepository).findAll();
    }

    // ================= Get Slot By Id =================

    @Test
    void getSlotById_ShouldReturnSlot() {

        when(slotRepository.findById("1"))
                .thenReturn(Optional.of(slot));

        Slot result = slotService.getSlotById("1");

        assertNotNull(result);
        assertEquals("Temple001", result.getTempleId());
    }

    // ================= Update Slot =================

    @Test
    void updateSlot_ShouldUpdateSuccessfully() {

        when(slotRepository.findById("1"))
                .thenReturn(Optional.of(slot));

        when(slotRepository.save(any(Slot.class)))
                .thenReturn(slot);

        Slot updated = new Slot();
        updated.setTempleId("Temple002");
        updated.setSlotTime("09:00 AM");
        updated.setCapacity(200);
        updated.setAvailableSeats(180);

        Slot result = slotService.updateSlot("1", updated);

        assertNotNull(result);
        assertEquals("Temple002", result.getTempleId());
        assertEquals("09:00 AM", result.getSlotTime());
        assertEquals(200, result.getCapacity());
        assertEquals(180, result.getAvailableSeats());

        verify(slotRepository).save(any(Slot.class));
    }

    // ================= Update Slot Not Found =================

    @Test
    void updateSlot_ShouldThrowException_WhenSlotNotFound() {

        when(slotRepository.findById("1"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> slotService.updateSlot("1", slot)
        );

        assertEquals("Slot not found", exception.getMessage());
    }

    // ================= Delete Slot =================

    @Test
    void deleteSlot_ShouldDeleteSuccessfully() {

        when(slotRepository.findById("1"))
                .thenReturn(Optional.of(slot));

        doNothing().when(slotRepository).deleteById("1");

        String result = slotService.deleteSlot("1");

        assertEquals("Slot deleted successfully", result);

        verify(slotRepository).deleteById("1");
    }

    // ================= Delete Slot Not Found =================

    @Test
    void deleteSlot_ShouldThrowException_WhenSlotNotFound() {

        when(slotRepository.findById("1"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> slotService.deleteSlot("1")
        );

        assertEquals("Slot not found", exception.getMessage());
    }
}