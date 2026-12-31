package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentDirectoryServiceTest {

    @Mock private UserRepository userRepository;
    @InjectMocks private StudentDirectoryService service;

    @Test
    void generateDirectoryAndCsv() {
        User u = new User();
        u.setId(UUID.randomUUID());
        u.setRegisterNumber("922522205001");
        u.setFullName("Test Student");
        u.setEmail("student@vsbec.edu.in");
        u.setRole("STUDENT");
        u.setStatus("ACTIVE");
        when(userRepository.findByRole("STUDENT")).thenReturn(List.of(u));

        var dir = service.generateDirectory();
        assertEquals(1, dir.size());
        assertTrue(service.generateDirectoryCsv().contains("922522205001"));
    }
}
