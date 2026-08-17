package com.github.suryakiran589.student_management.dto;

public class StudentResponseDTO {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    public StudentResponseDTO(){

    }
    public void setId(Long id){
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
