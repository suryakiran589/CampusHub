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

import com.github.suryakiran589.student_management.dto.CourseRequestDTO;
import com.github.suryakiran589.student_management.dto.CourseResponseDTO;
import com.github.suryakiran589.student_management.service.CourseService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/courses")
public class CourseController {
     private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseResponseDTO createCourse(@Valid @RequestBody CourseRequestDTO course) {
        return courseService.createCourse(course);
    }
    @GetMapping
    public Page<CourseResponseDTO> getAllCourses(@PageableDefault(size = 10, sort = "id") Pageable pageable){
        return courseService.getAllCourses(pageable);
    }
    @GetMapping("/{id}")
    public CourseResponseDTO getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourseById(@PathVariable Long id){
         courseService.deleteCourse(id);
         return ResponseEntity.ok("Course deleted successfully.");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCourseById(@PathVariable Long id,@Valid @RequestBody CourseRequestDTO courseUpdateData){
        courseService.updateCourse(id,courseUpdateData);
        return ResponseEntity.ok("Course updated successfully");
    }
}
