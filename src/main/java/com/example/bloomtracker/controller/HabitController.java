package com.example.bloomtracker.controller;

import com.example.bloomtracker.dto.HabitRequest;
import com.example.bloomtracker.enums.HabitStatus;
import com.example.bloomtracker.model.Habit;
import com.example.bloomtracker.service.HabitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/habits")
public class HabitController {

    private final HabitService service;

    public HabitController(HabitService service) {
        this.service = service;
    }

    // sanity check
    @GetMapping("/ping")
    public String ping() {
        return "Bloom Tracker is alive 🌸";
    }

    @PostMapping
    public Habit createHabit(@RequestBody HabitRequest request) {
        return service.createHabit(request.getName());
    }

    @GetMapping
    public Collection<Habit> getAllHabits() {
        return service.getAllHabits();
    }

    @PostMapping("/{id}/mark")
    public ResponseEntity<Habit> markHabit(
            @PathVariable int id,
            @RequestBody HabitRequest request
    ) {
        Habit habit = service.markHabit(id, request.getStatus());
        return habit != null
                ? ResponseEntity.ok(habit)
                : ResponseEntity.notFound().build();
    }
}
