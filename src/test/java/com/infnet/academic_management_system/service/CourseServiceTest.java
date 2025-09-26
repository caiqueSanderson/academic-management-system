package com.infnet.academic_management_system.service;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Student;
import com.infnet.academic_management_system.repository.CourseRepository;
import com.infnet.academic_management_system.repository.RegistrationsRepository;
import com.infnet.academic_management_system.repository.StudentRepositoryTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CourseServiceTest {
    @Mock
    private CourseRepository courseRepository;
    @Mock
    private StudentRepositoryTest studentRepository;
    @Mock
    private RegistrationsRepository registrationsRepository;

    @InjectMocks
    private CourseService courseService;

    private Course course;
    private Student student;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        course = Course.builder()
                .id("c1")
                .code("INF001")
                .name("Programação Java")
                .build();

        student = Student.builder()
                .id("s1")
                .name("João da Silva")
                .email("joao@email.com")
                .build();
    }

    @Test
    void registerCourse_shouldSaveAndReturnCourse() {
        when(courseRepository.save(course)).thenReturn(course);

        Course saved = courseService.registerCourse(course);

        assertNotNull(saved);
        assertEquals("INF001", saved.getCode());
        verify(courseRepository, times(1)).save(course);
    }
}
