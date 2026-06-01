 package com.example.recommender;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.recommender.repository.StudentRepository;
import com.example.recommender.repository.CourseRepository;
import com.example.recommender.model.Student;
import com.example.recommender.model.Course;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public void run(String... args) throws Exception {

        // Load Students
        BufferedReader studentReader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/students.txt"))
        );

        String line;
        while ((line = studentReader.readLine()) != null) {
            String[] parts = line.split(",");
            studentRepository.save(
                    new Student(
                            parts[0],
                            Double.parseDouble(parts[1]),
                            parts[2],
                            Integer.parseInt(parts[3])
                    )
            );
        }

        // Load Courses
        BufferedReader courseReader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/courses.txt"))
        );

        while ((line = courseReader.readLine()) != null) {
            String[] parts = line.split(",");
            courseRepository.save(
                    new Course(
                            parts[0],
                            Integer.parseInt(parts[1]),
                            parts[2],
                            Integer.parseInt(parts[3])
                    )
            );
        }
    }
}