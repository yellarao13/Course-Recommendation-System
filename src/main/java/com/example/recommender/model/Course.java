 package com.example.recommender.model;

import jakarta.persistence.*;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int credits;
    private String category;
    private int difficulty;

    public Course() {
    }

    public Course(String name, int credits, String category, int difficulty) {
        this.name = name;
        this.credits = credits;
        this.category = category;
        this.difficulty = difficulty;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
    public String getCategory() { return category; }
    public int getDifficulty() { return difficulty; }
}