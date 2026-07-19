package com.darshanease.darshanease.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "darshan_slots")
public class DarshanSlot {

    @Id
    private String id;

    private String templeId;
    private String date;
    private String slotTime;
    private int availableSeats;


    public DarshanSlot() {
    }


    public DarshanSlot(String templeId, String date, String slotTime, int availableSeats) {
        this.templeId = templeId;
        this.date = date;
        this.slotTime = slotTime;
        this.availableSeats = availableSeats;
    }


    public String getId() {
        return id;
    }

    public String getTempleId() {
        return templeId;
    }

    public String getDate() {
        return date;
    }

    public String getSlotTime() {
        return slotTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setTempleId(String templeId) {
        this.templeId = templeId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setSlotTime(String slotTime) {
        this.slotTime = slotTime;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}