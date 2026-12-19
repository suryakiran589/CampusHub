package com.github.suryakiran589.student_management.exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String email){
        super("Email already registered: " + email);
    }
}
