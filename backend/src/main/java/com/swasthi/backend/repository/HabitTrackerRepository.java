package com.swasthi.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.swasthi.backend.model.HabitTracker;

public interface HabitTrackerRepository extends MongoRepository<HabitTracker, String> {

}