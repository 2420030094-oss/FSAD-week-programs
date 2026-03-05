package com.example.demo.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.demo.model.Student;

@Component
public class StudentRunner implements CommandLineRunner {

    private final Student student;

    // Constructor Injection
    public StudentRunner(Student student) {
        this.student = student;
    }

    @Override
    public void run(String... args) throws Exception {
        student.display();
    }
}
