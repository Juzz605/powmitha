package com.example.bloomtracker.model;

import com.example.bloomtracker.enums.Mood;

import java.time.LocalDate;

public class Reflection {

    private int id;
    private String note;
    private Mood mood;
    private LocalDate date;

    public Reflection(int id, String note, Mood mood, LocalDate date) {
        this.id = id;
        this.note = note;
        this.mood = mood;
        this.date = date;
    }

    public int getId() { return id; }
    public String getNote() { return note; }
    public Mood getMood() { return mood; }
    public LocalDate getDate() { return date; }
}
