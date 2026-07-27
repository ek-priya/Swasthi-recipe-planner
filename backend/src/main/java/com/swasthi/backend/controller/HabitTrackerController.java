package com.swasthi.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swasthi.backend.model.HabitTracker;
import com.swasthi.backend.service.HabitTrackerService;

@RestController
@RequestMapping("/habit")
@CrossOrigin(origins = "*")
public class HabitTrackerController {

    @Autowired
    private HabitTrackerService service;

    @GetMapping
    public HabitTracker getTracker() {

        return service.getTracker();

    }

    @PostMapping("/complete")
    public HabitTracker completeToday() {

        return service.completeToday();

    }

    @PostMapping("/reset")
    public HabitTracker resetChallenge() {

        return service.resetChallenge();

    }

}