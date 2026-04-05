package com.example.fitness.service;

import org.springframework.stereotype.Service;

@Service
public class WorkoutService {

    public String getPlan(String goal, int weight, int age) {

        // 🔥 simple working response (no JSON errors)
        return "Goal: " + goal + "\n"
                + "Weight: " + weight + "\n"
                + "Age: " + age + "\n\n"
                + "Workout Plan:\n"
                + "Day 1: Chest + Triceps\n"
                + "Day 2: Back + Biceps\n"
                + "Day 3: Legs\n"
                + "Day 4: Shoulders + Abs\n\n"
                + "Diet: Eat high protein foods.";
    }
}