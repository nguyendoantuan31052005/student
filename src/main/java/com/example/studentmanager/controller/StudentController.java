package com.example.studentmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;

@Controller
public class StudentController {
    @Autowired
    private StudentRepository repository;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listStudents", repository.findAll());
        return "index";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        repository.save(student);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable(value = "id") Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}