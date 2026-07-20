package com.darshanease.darshanease.repository;

import com.darshanease.darshanease.model.Temple;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TempleRepository extends MongoRepository<Temple, String> {

    List<Temple> findByLocationContainingIgnoreCase(String location);

    List<Temple> findByTempleNameContainingIgnoreCase(String templeName);
}