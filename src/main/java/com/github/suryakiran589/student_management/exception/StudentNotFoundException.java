package com.github.suryakiran589.student_management.exception;

public class StudentNotFoundException extends RuntimeException{
    
    public StudentNotFoundException(Long id) {
        super("Student with id " + id + " not found");
    }
}
