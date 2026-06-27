package com.github.suryakiran589.student_management.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    
    public Student(Long id , String name){
        this.id = id;
        this.name = name;
    }
    public Long getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
}
