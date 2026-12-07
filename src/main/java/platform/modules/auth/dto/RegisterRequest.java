package platform.modules.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * SCC AUTH PROTOCOL: REGISTER REQUEST DTO
 * Encapsulates student registration data.
 */
public class RegisterRequest {

    @NotBlank(message = "Full name cannot be empty")
    private String fullName;

    @NotBlank(message = "Institutional email cannot be empty")
    @Email(message = "Invalid institutional email format")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 8, message = "Password must contain at least 8 characters")
    private String password;

    @NotBlank(message = "Role cannot be empty")
    private String role;

    private String college;

    private String mobile;

    private String skills;

    private String education;

    private String bio;

    private String profileImage;

    // ---------------- Constructors ----------------

    public RegisterRequest() {
    }

    public RegisterRequest(
            String fullName,
            String email,
            String password,
            String role,
            String college,
            String mobile,
            String skills,
            String education,
            String bio,
            String profileImage) {

        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.college = college;
        this.mobile = mobile;
        this.skills = skills;
        this.education = education;
        this.bio = bio;
        this.profileImage = profileImage;
    }

    // ---------------- Getters & Setters ----------------

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }
}