package com.infnet.academic_management_system.service;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import com.infnet.academic_management_system.model.Student;
import com.infnet.academic_management_system.repository.CourseRepository;
import com.infnet.academic_management_system.repository.RegistrationsRepository;
import com.infnet.academic_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final RegistrationsRepository registrationRepository;

    public CourseService(CourseRepository courseRepository,
                         StudentRepository studentRepository,
                         RegistrationsRepository registrationRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.registrationRepository = registrationRepository;
    }

    public Course registerCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> listCourse() {
        return courseRepository.findAll();
    }

    public Optional<Course> searchByCode(String code) {
        return courseRepository.findByCode(code);
    }

    public Registration allocateStudentToCourse(String courseId, String studentId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Registration registration = Registration.builder()
                .course(course)
                .student(student)
                .grade(null)
                .build();

        return registrationRepository.save(registration);
    }
}
