package com.github.suryakiran589.student_management.service;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.github.suryakiran589.student_management.model.Student;
@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();
    public StudentService() {

    students.add(new Student(1L, "Surya"));
    students.add(new Student(2L, "Ram"));
    students.add(new Student(3L, "Krishna"));
}
    public List<Student> getStudents(){
        return students;
    }
    public Student getStudentById(Long id) {

    for (Student student : students) {
        if (student.getId().equals(id)) {
            return student;
        }
    }

    return null;
}
    public String createStudent(Student student){
        students.add(student);
        return "successfully added student";
    }
}
