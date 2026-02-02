package com.example.bloomtracker.controller;

import com.example.bloomtracker.dto.GoalRequest;
import com.example.bloomtracker.model.Goal;
import com.example.bloomtracker.service.GoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/goals")
public class GoalController {

    private final GoalService service;

    public GoalController(GoalService service) {
        this.service = service;
    }

    @PostMapping
    public Goal createGoal(@RequestBody GoalRequest request) {
        return service.createGoal(request.getTitle());
    }

    @GetMapping
    public Collection<Goal> getAllGoals() {
        return service.getAllGoals();
    }

    @PutMapping("/{id}/progress")
    public ResponseEntity<Goal> updateProgress(
            @PathVariable int id,
            @RequestBody GoalRequest request
    ) {
        Goal goal = service.updateProgress(id, request.getProgress());
        return goal != null
                ? ResponseEntity.ok(goal)
                : ResponseEntity.notFound().build();
    }
}
