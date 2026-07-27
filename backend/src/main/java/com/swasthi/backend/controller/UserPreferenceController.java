package com.swasthi.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swasthi.backend.model.UserPreference;
import com.swasthi.backend.service.UserPreferenceService;

@RestController
@RequestMapping("/preferences")
@CrossOrigin(origins = "*")
public class UserPreferenceController {

    @Autowired
    private UserPreferenceService service;

    @PostMapping
    public UserPreference save(@RequestBody UserPreference preference) {

        return service.save(preference);

    }

    @GetMapping
    public UserPreference get() {

        return service.getPreference();

    }
}