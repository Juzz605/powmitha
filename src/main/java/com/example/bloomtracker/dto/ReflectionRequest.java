package com.example.bloomtracker.dto;

import com.example.bloomtracker.enums.Mood;

public class ReflectionRequest {

    private String note;
    private Mood mood;

    public String getNote() { return note; }
    public Mood getMood() { return mood; }
}
