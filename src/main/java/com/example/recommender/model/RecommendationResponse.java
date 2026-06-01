 package com.example.recommender.model;

import java.util.List;

public class RecommendationResponse {

    private List<Course> courses;
    private int totalWorkload;
    private String riskMessage;

    public RecommendationResponse(List<Course> courses, int totalWorkload, String riskMessage) {
        this.courses = courses;
        this.totalWorkload = totalWorkload;
        this.riskMessage = riskMessage;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public int getTotalWorkload() {
        return totalWorkload;
    }

    public String getRiskMessage() {
        return riskMessage;
    }
}