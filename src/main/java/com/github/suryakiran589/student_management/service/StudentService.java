package com.github.suryakiran589.student_management.service;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.github.suryakiran589.student_management.entity.Student;
import com.github.suryakiran589.student_management.repository.StudentRepository;
@Service
public class StudentService {
     private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
}
