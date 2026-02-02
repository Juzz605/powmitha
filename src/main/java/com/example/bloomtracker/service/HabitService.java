package com.example.bloomtracker.service;


import com.example.bloomtracker.enums.HabitStatus;
import com.example.bloomtracker.model.Habit;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class HabitService {

    private final Map<Integer, Habit> habits = new TreeMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public Habit createHabit(String name) {
        int id = idCounter.getAndIncrement();
        Habit habit = new Habit(id, name);
        habits.put(id, habit);
        return habit;
    }

    public Collection<Habit> getAllHabits() {
        return habits.values();
    }

    public Habit markHabit(int id, HabitStatus status) {
        Habit habit = habits.get(id);
        if (habit == null) return null;
        habit.mark(status);
        return habit;
    }
}
