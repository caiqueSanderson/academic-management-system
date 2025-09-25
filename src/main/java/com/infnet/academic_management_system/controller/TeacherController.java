package com.infnet.academic_management_system.controller;

import com.infnet.academic_management_system.config.JwtUtil;
import com.infnet.academic_management_system.service.TeacherService;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class TeacherController {
    private final AuthenticationManager authenticationManager;
    private final TeacherService teacherService;
    private final JwtUtil jwtUtil;

    public TeacherController(AuthenticationManager authenticationManager, TeacherService teacherService, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.teacherService = teacherService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        String token = jwtUtil.generateToken(auth.getName());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @Data
    public static class AuthRequest {
        private String email;
        private String password;
    }

    @Data
    public static class AuthResponse {
        private final String token;
    }
}
