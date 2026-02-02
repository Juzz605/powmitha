package com.example.bloomtracker.service;

import com.example.bloomtracker.enums.Mood;
import com.example.bloomtracker.model.Reflection;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ReflectionService {

    private final Map<LocalDate, Reflection> reflections = new TreeMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public Reflection addReflection(String note, Mood mood) {
        LocalDate today = LocalDate.now();
        Reflection reflection = new Reflection(
                idCounter.getAndIncrement(),
                note,
                mood,
                today
        );
        reflections.put(today, reflection);
        return reflection;
    }

    public Reflection getByDate(LocalDate date) {
        return reflections.get(date);
    }

    public Collection<Reflection> getAllReflections() {
        return reflections.values();
    }
}
