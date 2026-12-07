package platform.modules.auth.controller;

import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import platform.modules.auth.dto.LoginRequest;
import platform.modules.auth.dto.LoginResponse;
import platform.modules.auth.dto.RegisterRequest;
import platform.modules.auth.dto.RegisterResponse;
import platform.modules.auth.service.AuthService;
import platform.modules.notification.service.EmailNotificationService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final EmailNotificationService emailService;

    public AuthController(AuthService authService, EmailNotificationService emailService) {
        this.authService = authService;
        this.emailService = emailService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }

    /**
     * Response keys are kept identical to the legacy shape
     * (success/message/studentId/fullName/email) so the existing website and
     * mobile registration flows keep working without changes.
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerStudent(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse registered = authService.register(request);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Registration Successful. Check Your Email.",
                "studentId", registered.getStudentId(),
                "fullName", registered.getFullName(),
                "email", registered.getEmail()
        ));
    }

    @PostMapping("/request-otp")
    public ResponseEntity<Map<String, Object>> requestOTP(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        if (email == null || email.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Email is required"
            ));
        }

        String otp = String.valueOf((int) ((Math.random() * 900000) + 100000));
        try {
            emailService.sendOTP(email.trim(), otp);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(Map.of(
                    "success", false,
                    "message", "Failed to send OTP email: " + ex.getMessage()
            ));
        }

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Verification code transmitted to " + email.trim()
        ));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String, Object>> verifyOTP(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String otp = request.get("otp");

        if (email == null || email.isBlank() || otp == null || otp.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "verified", false,
                    "message", "Email and OTP are required"
            ));
        }

        boolean isValid = emailService.verifyOTP(email.trim(), otp.trim());
        if (isValid) {
            return ResponseEntity.ok(Map.of(
                    "verified", true,
                    "message", "Verified"
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                "verified", false,
                "message", "Invalid OTP"
        ));
    }
}