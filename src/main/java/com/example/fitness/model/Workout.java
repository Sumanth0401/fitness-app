package com.example.fitness.model;

public class Workout {

    private String day;
    private String focus;

    public Workout(String day, String focus) {
        this.day = day;
        this.focus = focus;
    }

    public String getDay() {
        return day;
    }

    public String getFocus() {
        return focus;
    }
}