package com.example.bloomtracker.controller;

import com.example.bloomtracker.dto.ReflectionRequest;
import com.example.bloomtracker.model.Reflection;
import com.example.bloomtracker.service.ReflectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Collection;

@RestController
@RequestMapping("/reflections")
public class ReflectionController {

    private final ReflectionService service;

    public ReflectionController(ReflectionService service) {
        this.service = service;
    }

    @PostMapping
    public Reflection addReflection(@RequestBody ReflectionRequest request) {
        return service.addReflection(
                request.getNote(),
                request.getMood()
        );
    }

    @GetMapping
    public Collection<Reflection> getAllReflections() {
        return service.getAllReflections();
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<Reflection> getByDate(@PathVariable String date) {
        LocalDate parsedDate = LocalDate.parse(date);
        Reflection reflection = service.getByDate(parsedDate);
        return reflection != null
                ? ResponseEntity.ok(reflection)
                : ResponseEntity.notFound().build();
    }
}
