package platform.modules.auth.dto;

/**
 * Login response DTO.
 *
 * Backward-compatible with the website (name/role/userId/experiencePoints/
 * email keys are read by login.js) and now also carries the JWT "token" so
 * both clients can authenticate subsequent requests.
 */
public class LoginResponse {

    private String name;
    private String role;
    private String status;
    private Long userId;
    private Integer experiencePoints;
    private String email;
    private String token;
    private String profileImage;

    public LoginResponse(String name, String role, String status, Long userId,
                         Integer experiencePoints, String email,
                         String token, String profileImage) {
        this.name = name;
        this.role = role;
        this.status = status;
        this.userId = userId;
        this.experiencePoints = experiencePoints;
        this.email = email;
        this.token = token;
        this.profileImage = profileImage;
    }

    // Getters only (Responses are read-only)
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getStatus() { return status; }
    public Long getUserId() { return userId; }
    public Integer getExperiencePoints() { return experiencePoints; }
    public String getEmail() { return email; }
    public String getToken() { return token; }
    public String getProfileImage() { return profileImage; }
}