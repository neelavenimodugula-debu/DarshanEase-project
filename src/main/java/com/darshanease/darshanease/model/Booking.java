package com.darshanease.darshanease.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "bookings")
public class Booking {

    @Id
    private String id;

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Temple ID is required")
    private String templeId;

    @NotBlank(message = "Slot ID is required")
    private String slotId;

    @NotBlank(message = "Booking date is required")
    private String bookingDate;

    @NotBlank(message = "Status is required")
    private String status;

    public Booking() {
    }

    public Booking(String userId, String templeId, String slotId,
                   String bookingDate, String status) {
        this.userId = userId;
        this.templeId = templeId;
        this.slotId = slotId;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getTempleId() {
        return templeId;
    }

    public String getSlotId() {
        return slotId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setTempleId(String templeId) {
        this.templeId = templeId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}