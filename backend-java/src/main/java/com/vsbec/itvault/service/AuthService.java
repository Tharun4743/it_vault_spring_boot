package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.UnauthorizedException;
import com.vsbec.itvault.repository.UserRepository;
import com.vsbec.itvault.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public Map<String, Object> login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new UnauthorizedException("Invalid username or password");
        }
        if (!user.getIsApproved()) {
            throw new UnauthorizedException("Account is pending advisor approval");
        }
        if ("INACTIVE".equalsIgnoreCase(user.getStatus()) || "DISABLED".equalsIgnoreCase(user.getStatus())) {
            throw new UnauthorizedException("Account is inactive");
        }

        String token = jwtTokenProvider.generateToken(
                user.getId(), user.getUsername(), user.getRole(), user.getIsCoordinator());

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("user", toSafeUserMap(user));
        return response;
    }

    public Map<String, Object> getCurrentUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UnauthorizedException("User not found"));
        return toSafeUserMap(user);
    }

    public Map<String, Object> toSafeUserMap(User user) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", user.getId());
        map.put("username", user.getUsername());
        map.put("email", user.getEmail());
        map.put("full_name", user.getFullName());
        map.put("role", user.getRole());
        map.put("register_number", user.getRegisterNumber());
        map.put("is_coordinator", user.getIsCoordinator());
        map.put("status", user.getStatus());
        map.put("avatar_url", user.getAvatarUrl());
        map.put("department_id", user.getDepartment() != null ? user.getDepartment().getId() : null);
        map.put("class_id", user.getAcademicClass() != null ? user.getAcademicClass().getId() : null);
        map.put("is_approved", user.getIsApproved());
        return map;
    }
}
