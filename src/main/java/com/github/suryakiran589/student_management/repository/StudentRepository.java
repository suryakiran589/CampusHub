package com.github.suryakiran589.student_management.repository;

import com.github.suryakiran589.student_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}