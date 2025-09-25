package com.infnet.academic_management_system.service;

import com.infnet.academic_management_system.model.Teacher;
import com.infnet.academic_management_system.repository.TeacherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TeacherServiceTest {
    private TeacherRepository teacherRepository;
    private TeacherService teacherService;

    @BeforeEach
    void setup(){
        teacherRepository = mock(TeacherRepository.class);
        teacherService = new TeacherService(teacherRepository);
    }

    @Test
    void shouldLoadTeacherByUsername() {
        Teacher teacher = new Teacher();
        teacher.setEmail("professor@infnet.edu.br");
        teacher.setPassword("123");

        when(teacherRepository.findByEmail("professor@infnet.edu.br"))
                .thenReturn(java.util.Optional.of(teacher));

        UserDetails user = teacherService.loadUserByUsername("professor@infnet.edu.br");

        assertNotNull(user);
        assertEquals("professor@infnet.edu.br", user.getUsername());
    }

    @Test
    void shouldThrowExceptionWhenTeacherNotFound() {
        when(teacherRepository.findByEmail("notfound@infnet.edu.br"))
                .thenReturn(java.util.Optional.empty());

        assertThrows(RuntimeException.class, () ->
                teacherService.loadUserByUsername("notfound@infnet.edu.br"));
    }
}
