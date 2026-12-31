package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.StudentSignupOtp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface StudentSignupOtpRepository extends JpaRepository<StudentSignupOtp, UUID> {
    Optional<StudentSignupOtp> findByRegisterNumber(String registerNumber);
    Optional<StudentSignupOtp> findByEmail(String email);
}
