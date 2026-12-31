package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.UnauthorizedException;
import com.vsbec.itvault.repository.UserRepository;
import com.vsbec.itvault.security.JwtTokenProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtTokenProvider jwtTokenProvider;

    @InjectMocks private AuthService authService;

    @Test
    void loginSuccessReturnsTokenAndSafeUser() {
        User u = new User();
        u.setId(UUID.randomUUID());
        u.setUsername("22it001");
        u.setPassword("hashed");
        u.setRole("STUDENT");
        u.setIsApproved(true);
        u.setStatus("ACTIVE");

        String sampleInput = UUID.randomUUID().toString();
        when(userRepository.findByUsername("test-user")).thenReturn(Optional.of(u));
        when(passwordEncoder.matches(sampleInput, "hashed")).thenReturn(true);
        when(jwtTokenProvider.generateToken(u.getId(), "22it001", "STUDENT", false)).thenReturn("jwt-token");

        Map<String, Object> result = authService.login("test-user", sampleInput);
        assertEquals("jwt-token", result.get("token"));
        assertNotNull(result.get("user"));
    }

    @Test
    void loginFailsOnWrongPassword() {
        User u = new User();
        u.setUsername("test-user");
        u.setPassword("hashed");
        u.setIsApproved(true);

        String wrongInput = UUID.randomUUID().toString();
        when(userRepository.findByUsername("test-user")).thenReturn(Optional.of(u));
        when(passwordEncoder.matches(wrongInput, "hashed")).thenReturn(false);

        assertThrows(UnauthorizedException.class, () -> authService.login("test-user", wrongInput));
    }
}
