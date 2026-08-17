package com.github.suryakiran589.student_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.suryakiran589.student_management.dto.StudentRequestDTO;
import com.github.suryakiran589.student_management.dto.StudentResponseDTO;
import com.github.suryakiran589.student_management.entity.Student;
import com.github.suryakiran589.student_management.exception.StudentNotFoundException;
import com.github.suryakiran589.student_management.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {
     private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponseDTO createStudent(@Valid @RequestBody StudentRequestDTO student) {
        return studentService.saveStudent(student);
    }
    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id){
         studentService.deleteStudentById(id);
         return ResponseEntity.ok("Student deleted successfully.");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudentById(@PathVariable Long id,@RequestBody Student studentUpdateData){
        studentService.updateStudentById(id,studentUpdateData);
        return ResponseEntity.ok("Student updated successfully");
    }
   
}
