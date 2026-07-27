package com.swasthi.backend.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.HabitTracker;
import com.swasthi.backend.repository.HabitTrackerRepository;

@Service
public class HabitTrackerService {

    @Autowired
    private HabitTrackerRepository repository;

    public HabitTracker getTracker() {

        List<HabitTracker> trackers = repository.findAll();

        if (trackers.isEmpty()) {

            HabitTracker tracker = new HabitTracker();

            repository.save(tracker);

            return tracker;
        }

        return trackers.get(0);
    }

    public HabitTracker completeToday() {

        HabitTracker tracker = getTracker();

        LocalDate today = LocalDate.now();

        if (tracker.getLastCompletedDate() != null) {

            LocalDate lastDate =
                    LocalDate.parse(tracker.getLastCompletedDate());

            long difference =
                    ChronoUnit.DAYS.between(lastDate, today);

            if (difference == 1) {

                tracker.setCurrentStreak(
                        tracker.getCurrentStreak() + 1);

            }

            else if (difference > 1) {

                tracker.setCurrentStreak(1);

            }

            else {

                return tracker;
            }

        } else {

            tracker.setCurrentStreak(1);

        }

        tracker.setCompletedDays(
                tracker.getCompletedDays() + 1);

        tracker.setLastCompletedDate(today.toString());

        if (tracker.getCurrentStreak()
                > tracker.getBestStreak()) {

            tracker.setBestStreak(
                    tracker.getCurrentStreak());

        }

        repository.save(tracker);

        return tracker;
    }

    public HabitTracker resetChallenge() {

        HabitTracker tracker = getTracker();

        tracker.setCurrentStreak(0);

        tracker.setCompletedDays(0);

        tracker.setLastCompletedDate(null);

        repository.save(tracker);

        return tracker;
    }
}