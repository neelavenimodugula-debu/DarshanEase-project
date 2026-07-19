package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.Booking;
import com.darshanease.darshanease.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@Tag(
        name = "Booking APIs",
        description = "Booking Management APIs"
)
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // ================= Book Ticket =================

    @Operation(summary = "Book a Temple Ticket")
    @PostMapping
    public Booking bookTicket(@Valid @RequestBody Booking booking) {

        return bookingService.bookTicket(booking);
    }

    // ================= Get All Bookings =================

    @Operation(summary = "Get All Bookings")
    @GetMapping
    public List<Booking> getAllBookings() {

        return bookingService.getAllBookings();
    }

    // ================= Get Booking By ID =================

    @Operation(summary = "Get Booking By ID")
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable String id) {

        return bookingService.getBookingById(id);
    }

    // ================= Delete Booking =================

    @Operation(summary = "Cancel Booking")
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable String id) {

        return bookingService.deleteBooking(id);
    }

    // ================= Get Bookings By User =================

    @Operation(summary = "Get Bookings By User")
    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable String userId) {

        return bookingService.getBookingsByUser(userId);
    }

    // ================= Get Bookings By Temple =================

    @Operation(summary = "Get Bookings By Temple")
    @GetMapping("/temple/{templeId}")
    public List<Booking> getBookingsByTemple(@PathVariable String templeId) {

        return bookingService.getBookingsByTemple(templeId);
    }

    // ================= Get Bookings By Slot =================

    @Operation(summary = "Get Bookings By Slot")
    @GetMapping("/slot/{slotId}")
    public List<Booking> getBookingsBySlot(@PathVariable String slotId) {

        return bookingService.getBookingsBySlot(slotId);
    }
}