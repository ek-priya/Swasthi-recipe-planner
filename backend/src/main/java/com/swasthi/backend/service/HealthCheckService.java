package com.swasthi.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.swasthi.backend.model.HealthCheck;
import com.swasthi.backend.repository.HealthCheckRepository;

@Service
public class HealthCheckService {

    private final HealthCheckRepository repository;

    public HealthCheckService(HealthCheckRepository repository) {
        this.repository = repository;
    }

    public HealthCheck saveMessage(String message) {
        HealthCheck healthCheck = new HealthCheck();
        healthCheck.setMessage(message);

        return repository.save(healthCheck);
    }

    public List<HealthCheck> getAll() {
        return repository.findAll();
    }
}
