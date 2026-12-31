package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.StudentSignupOtp;
import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.repository.AcademicClassRepository;
import com.vsbec.itvault.repository.DepartmentRepository;
import com.vsbec.itvault.repository.StudentSignupOtpRepository;
import com.vsbec.itvault.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class OtpAuthController {

    private static final Logger log = LoggerFactory.getLogger(OtpAuthController.class);
    private static final SecureRandom RANDOM = new SecureRandom();

    private final StudentSignupOtpRepository otpRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final AcademicClassRepository classRepository;
    private final PasswordEncoder passwordEncoder;
    private final com.vsbec.itvault.integration.EmailService emailService;

    public OtpAuthController(StudentSignupOtpRepository otpRepository,
                             UserRepository userRepository,
                             DepartmentRepository departmentRepository,
                             AcademicClassRepository classRepository,
                             PasswordEncoder passwordEncoder,
                             com.vsbec.itvault.integration.EmailService emailService) {
        this.otpRepository = otpRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.classRepository = classRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @PostMapping("/student-signup/request-otp")
    public ResponseEntity<Map<String, Object>> requestSignupOtp(@RequestBody Map<String, String> body) {
        String regNo = body.get("register_number");
        String email = body.get("email");
        String fullName = body.get("full_name");
        String password = body.get("password");

        if (regNo == null || email == null || fullName == null || password == null || password.length() < 6) {
            throw new BadRequestException("register_number, email, full_name, and password (6+ chars) are required");
        }
        if (userRepository.findByRegisterNumber(regNo).isPresent()) {
            throw new BadRequestException("Register number is already registered");
        }

        String otp = String.format("%06d", RANDOM.nextInt(1_000_000));
        StudentSignupOtp record = otpRepository.findByRegisterNumber(regNo)
                .orElseGet(StudentSignupOtp::new);
        record.setRegisterNumber(regNo);
        record.setEmail(email);
        record.setFullName(fullName);
        record.setPasswordHash(passwordEncoder.encode(password));
        if (body.get("department_id") != null && !body.get("department_id").isBlank()) {
            record.setDepartmentId(UUID.fromString(body.get("department_id")));
        }
        if (body.get("class_id") != null && !body.get("class_id").isBlank()) {
            record.setClassId(UUID.fromString(body.get("class_id")));
        }
        record.setOtpCode(otp);
        record.setAttempts(0);
        record.setExpiresAt(Instant.now().plus(Duration.ofMinutes(10)));
        record.setUpdatedAt(Instant.now());
        otpRepository.save(record);

        log.info("Generated student signup OTP for {} (expires in 10 min)", email);
        return ResponseEntity.ok(Map.of("sent", true, "message", "OTP generated. Configure SMTP/Brevo to deliver emails."));
    }

    @PostMapping("/student-signup/resend-otp")
    public ResponseEntity<Map<String, Object>> resendSignupOtp(@RequestBody Map<String, String> body) {
        String regNo = body.get("register_number");
        StudentSignupOtp record = otpRepository.findByRegisterNumber(regNo)
                .orElseThrow(() -> new BadRequestException("No pending signup found for register_number"));
        String otp = String.format("%06d", RANDOM.nextInt(1_000_000));
        record.setOtpCode(otp);
        record.setAttempts(0);
        record.setExpiresAt(Instant.now().plus(Duration.ofMinutes(10)));
        record.setUpdatedAt(Instant.now());
        otpRepository.save(record);
        return ResponseEntity.ok(Map.of("sent", true));
    }

    @PostMapping("/student-signup/verify-and-register")
    public ResponseEntity<Map<String, Object>> verifyAndRegister(@RequestBody Map<String, String> body) {
        String regNo = body.get("register_number");
        String otp = body.get("otp");
        StudentSignupOtp record = otpRepository.findByRegisterNumber(regNo)
                .orElseThrow(() -> new BadRequestException("No pending signup found"));

        if (record.getExpiresAt().isBefore(Instant.now())) {
            throw new BadRequestException("OTP has expired");
        }
        if (!record.getOtpCode().equals(otp)) {
            record.setAttempts(record.getAttempts() + 1);
            otpRepository.save(record);
            throw new BadRequestException("Invalid OTP");
        }

        User user = new User();
        user.setUsername(record.getRegisterNumber());
        user.setRegisterNumber(record.getRegisterNumber());
        user.setEmail(record.getEmail());
        user.setFullName(record.getFullName());
        user.setPassword(record.getPasswordHash());
        user.setRole("STUDENT");
        user.setIsApproved(false);
        user.setStatus("PENDING");
        if (record.getDepartmentId() != null) {
            departmentRepository.findById(record.getDepartmentId()).ifPresent(user::setDepartment);
        }
        if (record.getClassId() != null) {
            classRepository.findById(record.getClassId()).ifPresent(user::setAcademicClass);
        }
        userRepository.save(user);
        otpRepository.delete(record);

        return ResponseEntity.ok(Map.of("registered", true, "pending_approval", true));
    }

    @PostMapping("/forgot-password/request-otp")
    public ResponseEntity<Map<String, Object>> requestPasswordResetOtp(@RequestBody Map<String, String> body) {
        String identifier = body.getOrDefault("username", body.get("email"));
        if (identifier == null || identifier.isBlank()) {
            throw new BadRequestException("username or email is required");
        }
        User user = userRepository.findByUsername(identifier)
                .or(() -> userRepository.findByEmail(identifier))
                .orElseThrow(() -> new BadRequestException("Account not found"));

        String otp = String.format("%06d", RANDOM.nextInt(1_000_000));
        StudentSignupOtp record = otpRepository.findByRegisterNumber(user.getUsername())
                .orElseGet(StudentSignupOtp::new);
        record.setRegisterNumber(user.getUsername());
        record.setEmail(user.getEmail() == null ? "" : user.getEmail());
        record.setFullName(user.getFullName());
        record.setPasswordHash(user.getPassword());
        record.setOtpCode(otp);
        record.setAttempts(0);
        record.setExpiresAt(Instant.now().plus(Duration.ofMinutes(10)));
        record.setUpdatedAt(Instant.now());
        otpRepository.save(record);

        log.info("Generated password reset OTP for {}", user.getUsername());
        return ResponseEntity.ok(Map.of("sent", true));
    }

    @PostMapping("/forgot-password/verify-otp")
    public ResponseEntity<Map<String, Object>> verifyPasswordResetOtp(@RequestBody Map<String, String> body) {
        String identifier = body.getOrDefault("username", body.get("email"));
        String otp = body.get("otp");
        StudentSignupOtp record = otpRepository.findByRegisterNumber(identifier)
                .or(() -> otpRepository.findByEmail(identifier))
                .orElseThrow(() -> new BadRequestException("OTP request not found"));
        if (record.getExpiresAt().isBefore(Instant.now())) {
            throw new BadRequestException("OTP has expired");
        }
        if (!record.getOtpCode().equals(otp)) {
            throw new BadRequestException("Invalid OTP");
        }
        return ResponseEntity.ok(Map.of("verified", true));
    }

    @PostMapping("/forgot-password/reset")
    public ResponseEntity<Map<String, Object>> resetPasswordWithOtp(@RequestBody Map<String, String> body) {
        String identifier = body.getOrDefault("username", body.get("email"));
        String otp = body.get("otp");
        String newPassword = body.get("newPassword");
        if (newPassword == null || newPassword.length() < 6) {
            throw new BadRequestException("New password must be at least 6 characters");
        }
        StudentSignupOtp record = otpRepository.findByRegisterNumber(identifier)
                .or(() -> otpRepository.findByEmail(identifier))
                .orElseThrow(() -> new BadRequestException("OTP request not found"));
        if (record.getExpiresAt().isBefore(Instant.now()) || !record.getOtpCode().equals(otp)) {
            throw new BadRequestException("Invalid or expired OTP");
        }
        User user = userRepository.findByUsername(record.getRegisterNumber())
                .orElseThrow(() -> new BadRequestException("User not found"));
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        otpRepository.delete(record);
        return ResponseEntity.ok(Map.of("reset", true));
    }
}
