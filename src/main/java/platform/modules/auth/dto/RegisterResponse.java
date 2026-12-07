package platform.modules.auth.dto;

/**
 * Response payload for successful registration.
 */
public class RegisterResponse {

    private Long studentId;
    private String fullName;
    private String email;
    private String role;

    public RegisterResponse(Long studentId, String fullName, String email, String role) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}