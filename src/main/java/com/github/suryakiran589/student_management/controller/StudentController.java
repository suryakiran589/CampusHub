package com.github.suryakiran589.student_management.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@SecurityRequirement(name = "bearerAuth")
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
    public Page<StudentResponseDTO> getAllStudents(
        @PageableDefault(size = 10, sort = "id") Pageable pageable) {
    return studentService.getAllStudents(pageable);
}
    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id){
         studentService.deleteStudentById(id);
         return ResponseEntity.ok("Student deleted successfully.");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudentById(@PathVariable Long id,@Valid @RequestBody StudentRequestDTO studentUpdateData){
        studentService.updateStudentById(id,studentUpdateData);
        return ResponseEntity.ok("Student updated successfully");
    }
   
}
