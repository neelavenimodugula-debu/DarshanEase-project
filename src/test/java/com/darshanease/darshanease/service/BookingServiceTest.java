package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Booking;
import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.repository.BookingRepository;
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
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private SlotRepository slotRepository;

    @InjectMocks
    private BookingService bookingService;

    private Booking booking;
    private Slot slot;

    @BeforeEach
    void setUp() {

        booking = new Booking();
        booking.setId("BOOK001");
        booking.setUserId("USER001");
        booking.setTempleId("TEMP001");
        booking.setSlotId("SLOT001");
        booking.setBookingDate("2026-07-18");

        slot = new Slot();
        slot.setId("SLOT001");
        slot.setTempleId("TEMP001");
        slot.setSlotTime("08:00 AM");
        slot.setCapacity(100);
        slot.setAvailableSeats(10);
    }

    // ================= Book Ticket =================

    @Test
    void bookTicket_ShouldBookSuccessfully() {

        when(slotRepository.findById("SLOT001"))
                .thenReturn(Optional.of(slot));

        when(slotRepository.save(any(Slot.class)))
                .thenReturn(slot);

        when(bookingRepository.save(any(Booking.class)))
                .thenReturn(booking);

        Booking result = bookingService.bookTicket(booking);

        assertNotNull(result);
        assertEquals("BOOKED", result.getStatus());

        verify(slotRepository).save(any(Slot.class));
        verify(bookingRepository).save(any(Booking.class));
    }

    // ================= Slot Full =================

    @Test
    void bookTicket_ShouldThrowException_WhenSlotFull() {

        slot.setAvailableSeats(0);

        when(slotRepository.findById("SLOT001"))
                .thenReturn(Optional.of(slot));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> bookingService.bookTicket(booking)
        );

        assertEquals("Slot Full", exception.getMessage());
    }

    // ================= Slot Not Found =================

    @Test
    void bookTicket_ShouldThrowException_WhenSlotNotFound() {

        when(slotRepository.findById("SLOT001"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> bookingService.bookTicket(booking)
        );

        assertEquals("Slot not found", exception.getMessage());
    }

    // ================= Get All Bookings =================

    @Test
    void getAllBookings_ShouldReturnList() {

        when(bookingRepository.findAll())
                .thenReturn(Arrays.asList(booking));

        assertEquals(1, bookingService.getAllBookings().size());

        verify(bookingRepository).findAll();
    }

    // ================= Get Booking By Id =================

    @Test
    void getBookingById_ShouldReturnBooking() {

        when(bookingRepository.findById("BOOK001"))
                .thenReturn(Optional.of(booking));

        Booking result = bookingService.getBookingById("BOOK001");

        assertNotNull(result);
        assertEquals("USER001", result.getUserId());
    }

    // ================= Delete Booking =================

    @Test
    void deleteBooking_ShouldDeleteSuccessfully() {

        when(bookingRepository.findById("BOOK001"))
                .thenReturn(Optional.of(booking));

        when(slotRepository.findById("SLOT001"))
                .thenReturn(Optional.of(slot));

        when(slotRepository.save(any(Slot.class)))
                .thenReturn(slot);

        doNothing().when(bookingRepository).deleteById("BOOK001");

        String result = bookingService.deleteBooking("BOOK001");

        assertEquals("Booking cancelled successfully", result);

        verify(slotRepository).save(any(Slot.class));
        verify(bookingRepository).deleteById("BOOK001");
    }

    // ================= Get By User =================

    @Test
    void getBookingsByUser_ShouldReturnList() {

        when(bookingRepository.findByUserId("USER001"))
                .thenReturn(Arrays.asList(booking));

        assertEquals(1,
                bookingService.getBookingsByUser("USER001").size());
    }

    // ================= Get By Temple =================

    @Test
    void getBookingsByTemple_ShouldReturnList() {

        when(bookingRepository.findByTempleId("TEMP001"))
                .thenReturn(Arrays.asList(booking));

        assertEquals(1,
                bookingService.getBookingsByTemple("TEMP001").size());
    }

    // ================= Get By Slot =================

    @Test
    void getBookingsBySlot_ShouldReturnList() {

        when(bookingRepository.findBySlotId("SLOT001"))
                .thenReturn(Arrays.asList(booking));

        assertEquals(1,
                bookingService.getBookingsBySlot("SLOT001").size());
    }
}