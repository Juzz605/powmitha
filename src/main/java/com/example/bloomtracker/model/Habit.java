package com.example.bloomtracker.model;

import com.example.bloomtracker.enums.HabitStatus;

import java.time.LocalDate;

public class Habit {

    private int id;
    private String name;
    private HabitStatus status;
    private int streak;
    private LocalDate lastUpdated;

    public Habit(int id, String name) {
        this.id = id;
        this.name = name;
        this.status = HabitStatus.MISSED;
        this.streak = 0;
        this.lastUpdated = LocalDate.now();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public HabitStatus getStatus() { return status; }
    public int getStreak() { return streak; }

    public void mark(HabitStatus status) {
        if (status == HabitStatus.DONE) {
            streak++;
        } else {
            streak = 0;
        }
        this.status = status;
        this.lastUpdated = LocalDate.now();
    }
}
