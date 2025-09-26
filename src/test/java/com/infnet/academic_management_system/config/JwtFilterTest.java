package com.infnet.academic_management_system.config;

import com.infnet.academic_management_system.model.Teacher;
import com.infnet.academic_management_system.service.TeacherService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.mockito.Mockito.*;

class JwtFilterTest {

    private JwtFilter jwtFilter;
    private JwtUtil jwtUtil;
    private TeacherService teacherService;

    @BeforeEach
    void setup() {
        jwtUtil = mock(JwtUtil.class);
        teacherService = mock(TeacherService.class);

        jwtFilter = jwtFilter = new JwtFilter(jwtUtil, teacherService);

        SecurityContextHolder.clearContext();
    }

    @Test
    void doFilterInternal_shouldSetAuthentication_whenTokenValid() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(request.getHeader("Authorization")).thenReturn("Bearer validToken");
        when(jwtUtil.extractUsername("validToken")).thenReturn("teacher1");
        Teacher mockTeacher = mock(Teacher.class);
        when(teacherService.loadUserByUsername("teacher1")).thenReturn(mockTeacher);
        when(jwtUtil.validateToken("validToken", mockTeacher.getUsername())).thenReturn(true);

        jwtFilter.doFilterInternal(request, response, chain);

        verify(chain).doFilter(request, response);
        assert(SecurityContextHolder.getContext().getAuthentication() != null);
    }

    @Test
    void doFilterInternal_shouldNotSetAuthentication_whenNoHeader() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(request.getHeader("Authorization")).thenReturn(null);

        jwtFilter.doFilterInternal(request, response, chain);

        verify(chain).doFilter(request, response);
        assert(SecurityContextHolder.getContext().getAuthentication() == null);
    }
}