package com.swasthi.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.swasthi.backend.model.Reminder;

public interface ReminderRepository extends MongoRepository<Reminder, String> {

}