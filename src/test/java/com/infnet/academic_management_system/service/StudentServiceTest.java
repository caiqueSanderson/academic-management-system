package com.infnet.academic_management_system.service;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import com.infnet.academic_management_system.model.Student;
import com.infnet.academic_management_system.repository.CourseRepository;
import com.infnet.academic_management_system.repository.RegistrationsRepository;
import com.infnet.academic_management_system.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private RegistrationsRepository registrationsRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;
    private Course course;
    private Registration registration;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        student = Student.builder()
                .id("s1")
                .name("Maria Souza")
                .cpf("12345678900")
                .email("maria@email.com")
                .phone("9999-9999")
                .address("Rua A, 100")
                .registrations(new ArrayList<>())
                .build();

        course = Course.builder()
                .id("c1")
                .code("INF002")
                .name("Banco de Dados")
                .build();

        registration = Registration.builder()
                .id("r1")
                .student(student)
                .course(course)
                .grade(null)
                .build();
    }

    @Test
    void create_shouldSaveAndReturnStudent() {
        when(studentRepository.save(student)).thenReturn(student);

        Student saved = studentService.create(student);

        assertNotNull(saved);
        assertEquals("Maria Souza", saved.getName());
        verify(studentRepository, times(1)).save(student);
    }

    @Test
    void listAll_shouldReturnAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(student));

        List<Student> result = studentService.listAll();

        assertEquals(1, result.size());
        assertEquals("Maria Souza", result.get(0).getName());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    void register_shouldSaveRegistration() {
        when(studentRepository.findById("s1")).thenReturn(Optional.of(student));
        when(courseRepository.findById("c1")).thenReturn(Optional.of(course));
        when(registrationsRepository.save(any(Registration.class))).thenReturn(registration);

        Registration result = studentService.register("s1", "c1");

        assertNotNull(result);
        assertEquals("s1", result.getStudent().getId());
        assertEquals("c1", result.getCourse().getId());
        verify(studentRepository, times(1)).findById("s1");
        verify(courseRepository, times(1)).findById("c1");
        verify(registrationsRepository, times(1)).save(any(Registration.class));
    }

    @Test
    void register_shouldThrowWhenStudentNotFound() {
        when(studentRepository.findById("s1")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> studentService.register("s1", "c1"));

        assertEquals("Aluno não encontrado", ex.getMessage());
        verify(courseRepository, never()).findById(anyString());
        verify(registrationsRepository, never()).save(any());
    }

    @Test
    void register_shouldThrowWhenCourseNotFound() {
        when(studentRepository.findById("s1")).thenReturn(Optional.of(student));
        when(courseRepository.findById("c1")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> studentService.register("s1", "c1"));

        assertEquals("Disciplina não encontrada", ex.getMessage());
        verify(registrationsRepository, never()).save(any());
    }

    @Test
    void assignGrade_shouldUpdateAndSaveRegistration() {
        when(registrationsRepository.findById("r1")).thenReturn(Optional.of(registration));
        when(registrationsRepository.save(registration)).thenReturn(registration);

        Registration result = studentService.assignGrade("r1", 8.5);

        assertNotNull(result);
        assertEquals(8.5, result.getGrade());
        verify(registrationsRepository, times(1)).findById("r1");
        verify(registrationsRepository, times(1)).save(registration);
    }

    @Test
    void assignGrade_shouldThrowWhenRegistrationNotFound() {
        when(registrationsRepository.findById("r1")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> studentService.assignGrade("r1", 9.0));

        assertEquals("Matrícula não encontrada", ex.getMessage());
        verify(registrationsRepository, never()).save(any());
    }

    @Test
    void approvedInCourse_shouldReturnApprovedStudents() {
        when(courseRepository.findById("c1")).thenReturn(Optional.of(course));
        when(registrationsRepository.findByCourseIdAndGradeGreaterThanEqual("c1", 7.0))
                .thenReturn(List.of(Registration.builder().student(student).course(course).grade(8.0).build()));

        List<Student> result = studentService.approvedInCourse("c1");

        assertEquals(1, result.size());
        assertEquals("s1", result.get(0).getId());
        verify(courseRepository, times(1)).findById("c1");
        verify(registrationsRepository, times(1))
                .findByCourseIdAndGradeGreaterThanEqual("c1", 7.0);
    }

    @Test
    void approvedInCourse_shouldThrowWhenCourseNotFound() {
        when(courseRepository.findById("c1")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> studentService.approvedInCourse("c1"));

        assertEquals("Disciplina não encontrada", ex.getMessage());
    }

    @Test
    void reprovedInCourse_shouldReturnReprovedStudents() {
        when(courseRepository.findById("c1")).thenReturn(Optional.of(course));
        when(registrationsRepository.findByCourseIdAndGradeLessThan("c1", 7.0))
                .thenReturn(List.of(Registration.builder().student(student).course(course).grade(5.0).build()));

        List<Student> result = studentService.reprovedInCourse("c1");

        assertEquals(1, result.size());
        assertEquals("s1", result.get(0).getId());
        verify(courseRepository, times(1)).findById("c1");
        verify(registrationsRepository, times(1))
                .findByCourseIdAndGradeLessThan("c1", 7.0);
    }

    @Test
    void reprovedInCourse_shouldThrowWhenCourseNotFound() {
        when(courseRepository.findById("c1")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> studentService.reprovedInCourse("c1"));

        assertEquals("Disciplina não encontrada", ex.getMessage());
    }
}
