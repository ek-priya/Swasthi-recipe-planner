package com.swasthi.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.swasthi.backend.model.HealthCheck;

public interface HealthCheckRepository extends MongoRepository<HealthCheck, String> {
}