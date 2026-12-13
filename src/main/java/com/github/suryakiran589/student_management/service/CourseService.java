package com.github.suryakiran589.student_management.service;

import java.util.ArrayList;
import java.util.List;

import com.github.suryakiran589.student_management.dto.CourseRequestDTO;
import com.github.suryakiran589.student_management.dto.CourseResponseDTO;
import com.github.suryakiran589.student_management.entity.Course;
import com.github.suryakiran589.student_management.exception.CourseNotFoundException;
import com.github.suryakiran589.student_management.exception.StudentNotFoundException;
import com.github.suryakiran589.student_management.repository.CourseRepository;

public class CourseService {
            private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
    public CourseResponseDTO createCourse(CourseRequestDTO courseRequestDTO){
        Course course = new Course();
        course.setTitle(courseRequestDTO.getTitle());
        course.setCourseCode(courseRequestDTO.getCourseCode());
        course.setCapacity(courseRequestDTO.getCapacity());
        course.setCredits(courseRequestDTO.getCredits());
        course.setDescription(courseRequestDTO.getDescription());
        course.setDepartment(courseRequestDTO.getDepartment());
        course.setActive((true));
        Course createdCourse =courseRepository.save(course);
        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
        courseResponseDTO.setId(createdCourse.getId());
        courseResponseDTO.setActive(createdCourse.getActive());
        courseResponseDTO.setCapacity(createdCourse.getCapacity());
        courseResponseDTO.setCourseCode(createdCourse.getCourseCode());
        courseResponseDTO.setTitle(createdCourse.getTitle());
        courseResponseDTO.setDepartment(createdCourse.getDepartment());
        courseResponseDTO.setDescription(createdCourse.getDescription());
        courseResponseDTO.setCredits(createdCourse.getCredits());
        return courseResponseDTO;
    }
    public List<CourseResponseDTO> getAllCourses(){
        List<Course> courses = courseRepository.findAll();
        List<CourseResponseDTO> courseResponseDTOs = new ArrayList<>();
        for(Course course:courses){
            CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
             courseResponseDTO.setId(course.getId());
        courseResponseDTO.setActive(course.getActive());
        courseResponseDTO.setCapacity(course.getCapacity());
        courseResponseDTO.setCourseCode(course.getCourseCode());
        courseResponseDTO.setTitle(course.getTitle());
        courseResponseDTO.setDepartment(course.getDepartment());
        courseResponseDTO.setDescription(course.getDescription());
        courseResponseDTO.setCredits(course.getCredits());
        courseResponseDTOs.add(courseResponseDTO);
        }
        return courseResponseDTOs;
    }
    public CourseResponseDTO getCourseById(Long id){
        Course course = courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException(id));
        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
        courseResponseDTO.setId(course.getId());
        courseResponseDTO.setActive(course.getActive());
        courseResponseDTO.setCapacity(course.getCapacity());
        courseResponseDTO.setCourseCode(course.getCourseCode());
        courseResponseDTO.setTitle(course.getTitle());
        courseResponseDTO.setDepartment(course.getDepartment());
        courseResponseDTO.setDescription(course.getDescription());
        courseResponseDTO.setCredits(course.getCredits());
        return courseResponseDTO;
    }
   public CourseResponseDTO updateCourse(Long id,CourseRequestDTO courseUpdateData){
    Course course = courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException(id));
        course.setTitle(courseUpdateData.getTitle());
        course.setCourseCode(courseUpdateData.getCourseCode());
        course.setCapacity(courseUpdateData.getCapacity());
        course.setCredits(courseUpdateData.getCredits());
        course.setDescription(courseUpdateData.getDescription());
        course.setDepartment(courseUpdateData.getDepartment());
        Course createdCourse =courseRepository.save(course);
        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
        courseResponseDTO.setId(createdCourse.getId());
        courseResponseDTO.setActive(createdCourse.getActive());
        courseResponseDTO.setCapacity(createdCourse.getCapacity());
        courseResponseDTO.setCourseCode(createdCourse.getCourseCode());
        courseResponseDTO.setTitle(createdCourse.getTitle());
        courseResponseDTO.setDepartment(createdCourse.getDepartment());
        courseResponseDTO.setDescription(createdCourse.getDescription());
        courseResponseDTO.setCredits(createdCourse.getCredits());
        return courseResponseDTO;

   }
   public void deleteCourse(Long id){
    if(courseRepository.findById(id).isEmpty())
        {
            throw new CourseNotFoundException(id);
        }
         courseRepository.deleteById(id);
   }
}
