package com.coworkia.mvp.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secret", "coworkia_test_secret_at_least_32_chars");
        ReflectionTestUtils.setField(jwtUtil, "expirationMs", 43200000L);
    }

    @Test
    void generateTokenCanBeValidatedAndRead() {
        String token = jwtUtil.generateToken("user@coworkia.com");

        assertTrue(jwtUtil.isTokenValid(token));
        assertEquals("user@coworkia.com", jwtUtil.extractEmail(token));
    }
}
