package com.example.fitness.model;

public class Plan {

    private String push;
    private String pull;
    private String legs;
    private String vegDiet;
    private String nonVegDiet;

    public Plan(String push, String pull, String legs, String vegDiet, String nonVegDiet) {
        this.push = push;
        this.pull = pull;
        this.legs = legs;
        this.vegDiet = vegDiet;
        this.nonVegDiet = nonVegDiet;
    }

    public String getPush() { return push; }
    public String getPull() { return pull; }
    public String getLegs() { return legs; }
    public String getVegDiet() { return vegDiet; }
    public String getNonVegDiet() { return nonVegDiet; }
}