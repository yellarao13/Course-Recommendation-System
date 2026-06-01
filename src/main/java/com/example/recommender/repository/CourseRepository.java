 package com.example.recommender.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.recommender.model.Course;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCategory(String category);
}