 package com.example.recommender.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.recommender.repository.CourseRepository;
import com.example.recommender.repository.StudentRepository;
import com.example.recommender.model.Course;
import com.example.recommender.model.Student;
import com.example.recommender.model.RecommendationResponse;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class RecommendationController {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CourseRepository courseRepo;

    // =========================
    // 1. GET ALL STUDENTS
    // =========================
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // =========================
    // 2. ADD NEW STUDENT (MANUAL ENTRY)
    // =========================
    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }

    // =========================
    // 3. RECOMMEND COURSES
    // =========================
    @GetMapping("/recommend/{studentId}")
    public RecommendationResponse recommendCourses(@PathVariable Long studentId) {

        Student student = studentRepo.findById(studentId).orElse(null);

        if (student == null) {
            return new RecommendationResponse(null, 0, "Student not found");
        }

        List<Course> recommended = courseRepo.findAll().stream()
                .filter(course ->
                        course.getCategory().equalsIgnoreCase(student.getInterest())
                                && course.getCredits() <= student.getMaxCredits()
                )
                .sorted((c1, c2) ->
                        Integer.compare(c1.getDifficulty(), c2.getDifficulty())
                )
                .collect(Collectors.toList());

        int workload = recommended.stream()
                .mapToInt(course -> course.getDifficulty())
                .sum();

        String risk;

        if (student.getGpa() < 3.0 && workload > 6) {
            risk = "High Academic Risk ⚠";
        } else {
            risk = "Low Academic Risk ✅";
        }

        return new RecommendationResponse(recommended, workload, risk);
    }
}