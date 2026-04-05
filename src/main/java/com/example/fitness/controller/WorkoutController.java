package com.example.fitness.controller;

import com.example.fitness.service.WorkoutService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class WorkoutController {

    private final WorkoutService service;

    public WorkoutController(WorkoutService service) {
        this.service = service;
    }

    @GetMapping("/plan")
    public String plan(
            @RequestParam String goal,
            @RequestParam int weight,
            @RequestParam int age
    ) {
        return service.getPlan(goal, weight, age);
    }
}