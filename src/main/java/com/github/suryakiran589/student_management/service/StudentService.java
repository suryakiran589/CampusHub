package com.github.suryakiran589.student_management.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

import com.github.suryakiran589.student_management.dto.StudentRequestDTO;
import com.github.suryakiran589.student_management.dto.StudentResponseDTO;
import com.github.suryakiran589.student_management.entity.Student;
import com.github.suryakiran589.student_management.exception.StudentNotFoundException;
import com.github.suryakiran589.student_management.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        
    }

    public StudentResponseDTO saveStudent(StudentRequestDTO studentRequestDTO) {
        Student student = new Student();
        student.setAge(studentRequestDTO.getAge());
        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        Student createdStudent = studentRepository.save(student);
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setName(createdStudent.getName());
        studentResponseDTO.setId(createdStudent.getId());
        studentResponseDTO.setEmail(createdStudent.getEmail());
        studentResponseDTO.setAge(createdStudent.getAge());
        return studentResponseDTO;
    }

    public Page<StudentResponseDTO> getAllStudents(Pageable pageable) {
    Page<Student> students = studentRepository.findAll(pageable);

    return students.map(student -> {
        StudentResponseDTO dto = new StudentResponseDTO();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());

        return dto;
    });
}
    public StudentResponseDTO getStudentById(Long id) {
    Student student = studentRepository.findById(id)
        .orElseThrow(() -> new StudentNotFoundException(id));

    StudentResponseDTO dto = new StudentResponseDTO();
    dto.setId(student.getId());
    dto.setName(student.getName());
    dto.setEmail(student.getEmail());
    dto.setAge(student.getAge());

    return dto;
}
    public void deleteStudentById(Long id){
        if(studentRepository.findById(id).isEmpty())
        {
            throw new StudentNotFoundException(id);
        }
         studentRepository.deleteById(id);
    }
    public void updateStudentById(Long id,StudentRequestDTO studentUpdateData){
        Student student =  studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
        student.setAge(studentUpdateData.getAge());
        student.setEmail(studentUpdateData.getEmail());
        student.setName(studentUpdateData.getName());
        studentRepository.save(student);
    }
}
