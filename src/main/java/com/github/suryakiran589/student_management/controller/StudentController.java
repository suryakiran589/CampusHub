package com.github.suryakiran589.student_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.github.suryakiran589.student_management.model.Student;
import com.github.suryakiran589.student_management.service.StudentService;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.getStudents();
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(
            @PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    @PostMapping("/students")
    public String addStudent(@RequestBody Student student){
        return studentService.createStudent(student);
    }
}
