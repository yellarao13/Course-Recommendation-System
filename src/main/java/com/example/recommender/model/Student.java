 package com.example.recommender.model;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double gpa;
    private String interest;
    private int maxCredits;

    public Student() {
    }

    public Student(String name, double gpa, String interest, int maxCredits) {
        this.name = name;
        this.gpa = gpa;
        this.interest = interest;
        this.maxCredits = maxCredits;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }
    public String getInterest() { return interest; }
    public int getMaxCredits() { return maxCredits; }
}