package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername(String username);
    Optional<User> findByRegisterNumber(String registerNumber);
    Optional<User> findByEmail(String email);
    List<User> findByRole(String role);
    List<User> findByDepartmentId(UUID departmentId);
    List<User> findByAcademicClassId(UUID classId);
    List<User> findByRoleAndIsApprovedFalse(String role);
    long countByRole(String role);
    long countByRoleAndDepartmentId(String role, UUID departmentId);
    long countByRoleAndAcademicClassId(String role, UUID classId);
}
