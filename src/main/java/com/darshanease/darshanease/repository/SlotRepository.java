package com.darshanease.darshanease.repository;

import com.darshanease.darshanease.model.Slot;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SlotRepository extends MongoRepository<Slot, String> {

    List<Slot> findByTempleId(String templeId);

}