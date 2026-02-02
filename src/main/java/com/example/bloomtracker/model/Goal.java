package com.example.bloomtracker.model;

import com.example.bloomtracker.enums.GoalStatus;

import java.time.LocalDate;

public class Goal {

    private int id;
    private String title;
    private int progress; // 0 - 100
    private GoalStatus status;
    private LocalDate createdAt;

    public Goal(int id, String title) {
        this.id = id;
        this.title = title;
        this.progress = 0;
        this.status = GoalStatus.IN_PROGRESS;
        this.createdAt = LocalDate.now();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getProgress() { return progress; }
    public GoalStatus getStatus() { return status; }

    public void updateProgress(int progress) {
        this.progress = Math.min(progress, 100);
        if (this.progress >= 100) {
            this.status = GoalStatus.ACHIEVED;
        }
    }
}
