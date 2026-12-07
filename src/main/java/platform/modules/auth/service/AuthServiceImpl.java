package platform.modules.auth.service;

import java.time.LocalDateTime;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import platform.common.error.ErrorCode;
import platform.common.error.BusinessException;
import platform.modules.auth.dto.LoginRequest;
import platform.modules.auth.dto.LoginResponse;
import platform.modules.auth.dto.RegisterRequest;
import platform.modules.auth.dto.RegisterResponse;
import platform.modules.auth.exception.AuthenticationException;
import platform.modules.auth.exception.ResourceNotFoundException;
import platform.modules.auth.security.JwtService;
import platform.modules.auth.security.StudentUserDetailsService;
import platform.modules.notification.service.EmailNotificationService;
import platform.modules.student.entity.Student;
import platform.modules.student.repository.StudentRepository;

@Service
public class AuthServiceImpl implements AuthService {

    private final StudentRepository studentRepository;
    private final EmailNotificationService emailService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final StudentUserDetailsService userDetailsService;

    public AuthServiceImpl(
            StudentRepository studentRepository,
            EmailNotificationService emailService,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            StudentUserDetailsService userDetailsService) {

        this.studentRepository = studentRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Student user = studentRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Identity Not Found"));

        if (!isPasswordValid(user, request.getPassword())) {
            throw new AuthenticationException("Invalid Authentication Protocol");
        }

        // Update last login
        user.setLastLogin(LocalDateTime.now());
        studentRepository.save(user);

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(user.getEmail());

        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(
                user.getFullName(),
                user.getRole(),
                "success",
                user.getId(),
                user.getExperiencePoints(),
                user.getEmail(),
                token,
                user.getProfileImage()
        );
    }

    /**
     * Verifies a raw password against the stored one.
     *
     * Supports the legacy plain-text accounts that existed before BCrypt was
     * introduced: any account whose stored hash does not start with a BCrypt
     * marker is compared directly. New/updated passwords are always encoded.
     */
    private boolean isPasswordValid(Student user, String rawPassword) {

        String stored = user.getPassword();

        if (stored == null || rawPassword == null) {
            return false;
        }

        if (stored.startsWith("$2a$") || stored.startsWith("$2b$") || stored.startsWith("$2y$")) {
            return passwordEncoder.matches(rawPassword, stored);
        }

        return stored.equals(rawPassword);
    }

    @Override
    public RegisterResponse register(RegisterRequest request) {

        studentRepository.findByEmail(request.getEmail()).ifPresent(existing -> {
            throw new BusinessException(ErrorCode.DUPLICATE_RESOURCE,
                    "Email already registered");
        });

        Student student = new Student();

        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setRole(request.getRole());

        student.setPassword(passwordEncoder.encode(request.getPassword()));

        student.setCollege(request.getCollege());
        student.setMobile(request.getMobile());
        student.setSkills(request.getSkills());
        student.setEducation(request.getEducation());
        student.setBio(request.getBio());
        student.setProfileImage(request.getProfileImage());

        Student savedStudent = studentRepository.save(student);

        emailService.sendWelcomeEmail(
                savedStudent.getEmail(),
                savedStudent.getFullName()
        );

        return new RegisterResponse(
                savedStudent.getId(),
                savedStudent.getFullName(),
                savedStudent.getEmail(),
                savedStudent.getRole()
        );
    }
}