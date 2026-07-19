package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Booking;
import com.darshanease.darshanease.model.Slot;
import com.darshanease.darshanease.repository.BookingRepository;
import com.darshanease.darshanease.repository.SlotRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private static final Logger logger =
            LoggerFactory.getLogger(BookingService.class);

    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;

    public BookingService(
            BookingRepository bookingRepository,
            SlotRepository slotRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.slotRepository = slotRepository;
    }

    // ================= Book Ticket =================

    public Booking bookTicket(Booking booking) {

        logger.info("Booking request received for userId: {}", booking.getUserId());

        Slot slot = slotRepository.findById(booking.getSlotId())
                .orElseThrow(() -> {
                    logger.error("Slot not found: {}", booking.getSlotId());
                    return new RuntimeException("Slot not found");
                });

        logger.info("Slot found: {}", slot.getId());

        if (slot.getAvailableSeats() <= 0) {

            logger.warn("Slot is full: {}", slot.getId());

            throw new RuntimeException("Slot Full");
        }

        slot.setAvailableSeats(slot.getAvailableSeats() - 1);
        slotRepository.save(slot);

        logger.info("Available seats updated. Remaining seats: {}",
                slot.getAvailableSeats());

        booking.setStatus("BOOKED");

        Booking savedBooking = bookingRepository.save(booking);

        logger.info("Booking created successfully. Booking ID: {}",
                savedBooking.getId());

        return savedBooking;
    }

    // ================= Get All Bookings =================

    public List<Booking> getAllBookings() {

        logger.info("Fetching all bookings");

        return bookingRepository.findAll();
    }

    // ================= Get Booking By ID =================

    public Booking getBookingById(String id) {

        logger.info("Fetching booking with ID: {}", id);

        return bookingRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Booking not found: {}", id);
                    return new RuntimeException("Booking not found");
                });
    }

    // ================= Delete Booking =================

    public String deleteBooking(String id) {

        logger.info("Booking cancellation request received. Booking ID: {}", id);

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Booking not found: {}", id);
                    return new RuntimeException("Booking not found");
                });

        Slot slot = slotRepository.findById(booking.getSlotId())
                .orElseThrow(() -> {
                    logger.error("Slot not found: {}", booking.getSlotId());
                    return new RuntimeException("Slot not found");
                });

        slot.setAvailableSeats(slot.getAvailableSeats() + 1);
        slotRepository.save(slot);

        logger.info("Seat restored successfully. Available seats: {}",
                slot.getAvailableSeats());

        bookingRepository.deleteById(id);

        logger.info("Booking cancelled successfully. Booking ID: {}", id);

        return "Booking cancelled successfully";
    }

    // ================= Get Bookings By User =================

    public List<Booking> getBookingsByUser(String userId) {

        logger.info("Fetching bookings for userId: {}", userId);

        return bookingRepository.findByUserId(userId);
    }

    // ================= Get Bookings By Temple =================

    public List<Booking> getBookingsByTemple(String templeId) {

        logger.info("Fetching bookings for templeId: {}", templeId);

        return bookingRepository.findByTempleId(templeId);
    }

    // ================= Get Bookings By Slot =================

    public List<Booking> getBookingsBySlot(String slotId) {

        logger.info("Fetching bookings for slotId: {}", slotId);

        return bookingRepository.findBySlotId(slotId);
    }
}