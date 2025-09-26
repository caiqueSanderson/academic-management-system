package com.infnet.academic_management_system.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setup() {
        jwtUtil = new JwtUtil();
    }

    @Test
    void generateToken_shouldReturnNonNullToken() {
        String token = jwtUtil.generateToken("teacher1");
        assertNotNull(token, "O token gerado não deve ser nulo");
    }

    @Test
    void extractUsername_shouldReturnCorrectUsername() {
        String token = jwtUtil.generateToken("teacher1");
        String username = jwtUtil.extractUsername(token);
        assertEquals("teacher1", username, "O username extraído deve ser igual ao fornecido");
    }

    @Test
    void validateToken_shouldReturnTrueForValidToken() {
        String token = jwtUtil.generateToken("teacher1");
        assertTrue(jwtUtil.validateToken(token, "teacher1"), "O token válido deve ser validado como verdadeiro");
    }

    @Test
    void validateToken_shouldReturnFalseForWrongUsername() {
        String token = jwtUtil.generateToken("teacher1");
        assertFalse(jwtUtil.validateToken(token, "teacher2"), "O token com username diferente não deve ser validado");
    }

    @Test
    void isTokenExpired_shouldReturnTrueForExpiredToken() throws InterruptedException {
        JwtUtil shortLivedJwtUtil = new JwtUtil(500);

        String token = shortLivedJwtUtil.generateToken("teacher1");
        Thread.sleep(600);

        assertThrows(io.jsonwebtoken.ExpiredJwtException.class, () -> {
            shortLivedJwtUtil.validateToken(token, "teacher1");
        });
    }

}