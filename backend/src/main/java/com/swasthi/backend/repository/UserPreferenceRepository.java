package com.swasthi.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.swasthi.backend.model.UserPreference;

public interface UserPreferenceRepository
        extends MongoRepository<UserPreference, String> {

}