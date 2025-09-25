package com.infnet.academic_management_system.service;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import com.infnet.academic_management_system.model.Student;
import com.infnet.academic_management_system.repository.CourseRepository;
import com.infnet.academic_management_system.repository.RegistrationsRepository;
import com.infnet.academic_management_system.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final RegistrationsRepository registrationsRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository, RegistrationsRepository registrationsRepository){
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.registrationsRepository = registrationsRepository;
    }

    public Student create(Student student) {
        return studentRepository.save(student);
    }


    public List<Student> listAll() {
        return studentRepository.findAll();
    }


    @Transactional
    public Registration register(String studentId, String disciplineId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
        Course course = courseRepository.findById(disciplineId).orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));
        Registration registration =  Registration.builder().student(student).course(course).grade(null).build();
        return registrationsRepository.save(registration);
    }


    @Transactional
    public Registration assignGrade(String registrationId, Double grade) {
        Registration m = registrationsRepository.findById(registrationId).orElseThrow(() -> new RuntimeException("Matrícula não encontrada"));
        m.setGrade(grade);
        return registrationsRepository.save(m);
    }


    public List<Student> approvedInCourse(String courseId) {
        Course d = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        return registrationsRepository.findByCourseIdAndGradeGreaterThanEqual(d.getId(), 7.0)
                .stream()
                .map(Registration::getStudent)
                .toList();
    }

    public List<Student> reprovedInCourse(String courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        return registrationsRepository.findByCourseIdAndGradeLessThan(course.getId(), 7.0)
                .stream()
                .map(Registration::getStudent)
                .toList();
    }

}
