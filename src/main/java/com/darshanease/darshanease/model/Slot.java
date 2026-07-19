package com.darshanease.darshanease.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "slots")
public class Slot {

    @Id
    private String id;

    @NotBlank(message = "Temple ID is required")
    private String templeId;

    @NotBlank(message = "Slot time is required")
    private String slotTime;

    @Min(value = 1, message = "Capacity must be greater than 0")
    private int capacity;

    @Min(value = 0, message = "Available seats cannot be negative")
    private int availableSeats;

    public Slot() {
    }

    public Slot(String id, String templeId, String slotTime,
                int capacity, int availableSeats) {
        this.id = id;
        this.templeId = templeId;
        this.slotTime = slotTime;
        this.capacity = capacity;
        this.availableSeats = availableSeats;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTempleId() {
        return templeId;
    }

    public void setTempleId(String templeId) {
        this.templeId = templeId;
    }

    public String getSlotTime() {
        return slotTime;
    }

    public void setSlotTime(String slotTime) {
        this.slotTime = slotTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}