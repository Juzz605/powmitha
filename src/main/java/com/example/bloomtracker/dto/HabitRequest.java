package com.example.bloomtracker.dto;

import com.example.bloomtracker.enums.HabitStatus;

public class HabitRequest {

    private String name;
    private HabitStatus status;

    public String getName() { return name; }
    public HabitStatus getStatus() { return status; }
}
