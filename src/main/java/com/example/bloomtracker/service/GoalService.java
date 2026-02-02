package com.example.bloomtracker.service;

import com.example.bloomtracker.model.Goal;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class GoalService {

    private final Map<Integer, Goal> goals = new TreeMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public Goal createGoal(String title) {
        int id = idCounter.getAndIncrement();
        Goal goal = new Goal(id, title);
        goals.put(id, goal);
        return goal;
    }

    public Collection<Goal> getAllGoals() {
        return goals.values();
    }

    public Goal updateProgress(int id, int progress) {
        Goal goal = goals.get(id);
        if (goal == null) return null;
        goal.updateProgress(progress);
        return goal;
    }
}
