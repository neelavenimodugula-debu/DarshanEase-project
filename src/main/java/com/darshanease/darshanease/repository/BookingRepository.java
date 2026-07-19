package com.darshanease.darshanease.repository;

import com.darshanease.darshanease.model.Booking;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {

    List<Booking> findByUserId(String userId);

    List<Booking> findByTempleId(String templeId);

    List<Booking> findBySlotId(String slotId);

}