package com.example.fitness.model;

import jakarta.persistence.*;

@Entity
@Table(name = "plans")
public class PlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String goal;
    private int weight;
    private int age;

    @Column(columnDefinition = "TEXT")
    private String workout;

    @Column(columnDefinition = "TEXT")
    private String diet;

    // getters & setters
    public Long getId() { return id; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getWorkout() { return workout; }
    public void setWorkout(String workout) { this.workout = workout; }

    public String getDiet() { return diet; }
    public void setDiet(String diet) { this.diet = diet; }
}