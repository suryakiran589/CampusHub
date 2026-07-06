package com.github.suryakiran589.student_management.service;

import org.springframework.stereotype.Service;

import java.rmi.StubNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.github.suryakiran589.student_management.entity.Student;
import com.github.suryakiran589.student_management.exception.StudentNotFoundException;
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

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> getStudentById(Long id){
        return studentRepository.findById(id);
    }
    public void deleteStudentById(Long id){
        if(studentRepository.findById(id).isEmpty())
        {
            throw new StudentNotFoundException(id);
        }
         studentRepository.deleteById(id);
    }
    public void updateStudentById(Long id,Student studentUpdateData){
        Student student =  studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
        student.setAge(studentUpdateData.getAge());
        student.setEmail(studentUpdateData.getEmail());
        student.setName(studentUpdateData.getName());
        studentRepository.save(student);
    }
}
