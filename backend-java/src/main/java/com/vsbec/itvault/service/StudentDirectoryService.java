package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StudentDirectoryService {

    private final UserRepository userRepository;

    public StudentDirectoryService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Map<String, Object>> generateDirectory() {
        List<User> students = userRepository.findByRole("STUDENT");
        return students.stream().map(s -> Map.<String, Object>of(
                "id", s.getId(),
                "register_number", s.getRegisterNumber() == null ? "" : s.getRegisterNumber(),
                "full_name", s.getFullName(),
                "email", s.getEmail() == null ? "" : s.getEmail(),
                "status", s.getStatus() == null ? "ACTIVE" : s.getStatus(),
                "is_coordinator", s.getIsCoordinator()
        )).toList();
    }

    public String generateDirectoryCsv() {
        StringBuilder csv = new StringBuilder("register_number,full_name,email,status,is_coordinator\n");
        for (User s : userRepository.findByRole("STUDENT")) {
            csv.append(s.getRegisterNumber() == null ? "" : s.getRegisterNumber()).append(",")
               .append(s.getFullName()).append(",")
               .append(s.getEmail() == null ? "" : s.getEmail()).append(",")
               .append(s.getStatus() == null ? "ACTIVE" : s.getStatus()).append(",")
               .append(s.getIsCoordinator()).append("\n");
        }
        return csv.toString();
    }
}
