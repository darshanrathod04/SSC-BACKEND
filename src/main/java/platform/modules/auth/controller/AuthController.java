package platform.modules.auth.controller;

import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import platform.modules.auth.dto.LoginRequest;
import platform.modules.auth.dto.LoginResponse;
import platform.modules.auth.dto.RegisterRequest;
import platform.modules.auth.dto.RegisterResponse;
import platform.modules.auth.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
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
}