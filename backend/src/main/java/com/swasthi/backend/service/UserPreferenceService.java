package com.swasthi.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.UserPreference;
import com.swasthi.backend.repository.UserPreferenceRepository;

@Service
public class UserPreferenceService {

    @Autowired
    private UserPreferenceRepository repository;

    public UserPreference save(UserPreference preference) {

        return repository.save(preference);

    }

    public UserPreference getPreference() {

        List<UserPreference> list = repository.findAll();

        if (list.isEmpty()) {

            return null;

        }

        return list.get(0);

    }
}