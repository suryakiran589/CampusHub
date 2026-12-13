package com.github.suryakiran589.student_management.exception;

public class CourseNotFoundException extends RuntimeException{
    public CourseNotFoundException(Long id){
        super("course with id "+id+" not found");
    }
}
