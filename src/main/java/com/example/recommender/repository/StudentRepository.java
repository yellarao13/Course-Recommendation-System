 package com.example.recommender.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.recommender.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}