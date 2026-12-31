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

        when(userRepository.findByUsername("22it001")).thenReturn(Optional.of(u));
        when(passwordEncoder.matches("secret123", "hashed")).thenReturn(true);
        when(jwtTokenProvider.generateToken(u.getId(), "22it001", "STUDENT", false)).thenReturn("jwt-token");

        Map<String, Object> result = authService.login("22it001", "secret123");
        assertEquals("jwt-token", result.get("token"));
        assertNotNull(result.get("user"));
    }

    @Test
    void loginFailsOnWrongPassword() {
        User u = new User();
        u.setUsername("22it001");
        u.setPassword("hashed");
        u.setIsApproved(true);

        when(userRepository.findByUsername("22it001")).thenReturn(Optional.of(u));
        when(passwordEncoder.matches("wrong", "hashed")).thenReturn(false);

        assertThrows(UnauthorizedException.class, () -> authService.login("22it001", "wrong"));
    }
}
