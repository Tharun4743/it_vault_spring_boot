package com.vsbec.itvault.security;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class JwtTokenProviderTest {

    @Test
    void generateAndValidateToken() {
        JwtTokenProvider provider = new JwtTokenProvider(
                "test-secret-key-that-is-definitely-longer-than-32-bytes-123456", 60000);
        UUID userId = UUID.randomUUID();
        String token = provider.generateToken(userId, "testuser", "HOD", false);

        assertTrue(provider.validateToken(token));
        assertEquals(userId, provider.getUserId(token));
        assertEquals("HOD", provider.getRole(token));
        assertFalse(provider.isCoordinator(token));
    }

    @Test
    void rejectTamperedToken() {
        JwtTokenProvider provider = new JwtTokenProvider(
                "test-secret-key-that-is-definitely-longer-than-32-bytes-123456", 60000);
        assertFalse(provider.validateToken("not.a.valid.jwt"));
    }
}
