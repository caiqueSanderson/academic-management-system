package com.infnet.academic_management_system.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.academic_management_system.config.JwtFilter;
import com.infnet.academic_management_system.config.JwtUtil;
import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import com.infnet.academic_management_system.service.CourseService;
import com.infnet.academic_management_system.service.TeacherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = CourseController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
@AutoConfigureMockMvc(addFilters = false)
public class CourseControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CourseService courseService;
    @MockBean
    private TeacherService teacherService;


    @MockBean
    private JwtUtil jwtUtil;
    @MockBean
    private JwtFilter jwtFilter;


    @Autowired
    private ObjectMapper objectMapper;

    private Course course;

    @BeforeEach
    void setUp() {
        course = Course.builder()
                .id("1")
                .name("Engenharia de Software")
                .code("ENG-SW-01")
                .build();
    }

    @Test
    void createCourse_shouldReturnCreatedCourse() throws Exception {
        Mockito.when(courseService.registerCourse(any(Course.class))).thenReturn(course);

        mockMvc.perform(post("/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(course)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Engenharia de Software"))
                .andExpect(jsonPath("$.code").value("ENG-SW-01"));
    }

    @Test
    void listAll_shouldReturnListOfCourses() throws Exception {
        List<Course> courses = Collections.singletonList(course);
        Mockito.when(courseService.listCourse()).thenReturn(courses);

        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].name").value("Engenharia de Software"))
                .andExpect(jsonPath("$[0].code").value("ENG-SW-01"));
    }

    @Test
    void allocateStudent_shouldReturnRegistration() throws Exception {
        Registration registration = Registration.builder()
                .id("r1")
                .course(course)
                .student(null)
                .grade(null)
                .build();

        Mockito.when(courseService.allocateStudentToCourse(eq("1"), eq("10")))
                .thenReturn(registration);

        mockMvc.perform(post("/courses/1/allocate/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("r1"))
                .andExpect(jsonPath("$.course.id").value("1"))
                .andExpect(jsonPath("$.course.code").value("ENG-SW-01"));
    }
}
