package com.swasthi.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.swasthi.backend.model.HealthCheck;
import com.swasthi.backend.service.HealthCheckService;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthCheckController {

    private final HealthCheckService service;

    public HealthCheckController(HealthCheckService service) {
        this.service = service;
    }

    @GetMapping
    public String health() {
        return "Backend Running!";
    }

    @PostMapping
    public HealthCheck save(@RequestParam String message) {
        return service.saveMessage(message);
    }

    @GetMapping("/all")
    public List<HealthCheck> getAll() {
        return service.getAll();
    }
}