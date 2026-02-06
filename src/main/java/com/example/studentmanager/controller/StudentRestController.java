package com.example.studentmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;

@RestController
@RequestMapping("/api")
public class StudentRestController {
    @Autowired
    private StudentRepository repository;

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}