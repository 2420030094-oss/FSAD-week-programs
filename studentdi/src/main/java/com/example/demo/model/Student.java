package com.example.demo.model;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class Student {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // Constructor Injection
    public Student(
            @Value("${student.id}") int studentId,
            @Value("${student.name}") String name,
            @Value("${student.course}") String course,
            @Value("${student.year}") int year) {

        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    // Setter Injection
    @Value("${student.course}")
    public void setCourse(String course) {
        this.course = course;
    }

    @Value("${student.year}")
    public void setYear(int year) {
        this.year = year;
    }

    // Display Method
    public void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name : " + name);
        System.out.println("Course : " + course);
        System.out.println("Year : " + year);
    }
}
