package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.model.Admin;
import com.darshanease.darshanease.model.Booking;
import com.darshanease.darshanease.model.Temple;
import com.darshanease.darshanease.repository.BookingRepository;
import com.darshanease.darshanease.repository.TempleRepository;
import com.darshanease.darshanease.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(
        name = "Admin APIs",
        description = "Admin Management APIs"
)
public class AdminController {

    private final TempleRepository templeRepository;
    private final BookingRepository bookingRepository;
    private final AdminService adminService;

    public AdminController(
            TempleRepository templeRepository,
            BookingRepository bookingRepository,
            AdminService adminService
    ) {
        this.templeRepository = templeRepository;
        this.bookingRepository = bookingRepository;
        this.adminService = adminService;
    }

    // ================= ADMIN =================

    @Operation(summary = "Register Admin")
    @PostMapping("/register")
    public String register(@Valid @RequestBody Admin admin) {
        return adminService.register(admin);
    }

    @Operation(summary = "Admin Login")
    @PostMapping("/login")
    public String login(@Valid @RequestBody Admin admin) {
        return adminService.login(admin);
    }

    // ================= TEMPLE =================

    @Operation(summary = "Add Temple")
    @PostMapping("/temples")
    public Temple addTemple(@Valid @RequestBody Temple temple) {
        return templeRepository.save(temple);
    }

    @Operation(summary = "Get All Temples")
    @GetMapping("/temples")
    public List<Temple> getAllTemples() {
        return templeRepository.findAll();
    }

    @Operation(summary = "Update Temple")
    @PutMapping("/temples/{id}")
    public Temple updateTemple(
            @PathVariable String id,
            @Valid @RequestBody Temple updatedTemple
    ) {

        Temple temple = templeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Temple not found"));

        temple.setTempleName(updatedTemple.getTempleName());
        temple.setLocation(updatedTemple.getLocation());
        temple.setDescription(updatedTemple.getDescription());
        temple.setOpeningTime(updatedTemple.getOpeningTime());
        temple.setClosingTime(updatedTemple.getClosingTime());

        return templeRepository.save(temple);
    }

    @Operation(summary = "Delete Temple")
    @DeleteMapping("/temples/{id}")
    public String deleteTemple(@PathVariable String id) {

        Temple temple = templeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Temple not found"));

        templeRepository.delete(temple);

        return "Temple deleted successfully";
    }

    // ================= BOOKINGS =================

    @Operation(summary = "Get All Bookings")
    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Operation(summary = "Get Booking By ID")
    @GetMapping("/bookings/{id}")
    public Booking getBookingById(@PathVariable String id) {

        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
}