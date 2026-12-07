package platform.modules.certificate.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * Validated request payload for issuing a certificate.
 */
public class CreateCertificateRequest {

    @NotBlank(message = "Title is mandatory")
    private String title;

    private String issuer;
    private String category;
    private String issueDate;

    /** Optional - generated when absent. */
    private String credentialId;

    private Long studentId;
    private String studentName;
    private Integer xpEarned;
    private Boolean verified;
    private Boolean featured;
    private List<String> skills;
    private String description;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIssuer() { return issuer; }
    public void setIssuer(String issuer) { this.issuer = issuer; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getIssueDate() { return issueDate; }
    public void setIssueDate(String issueDate) { this.issueDate = issueDate; }

    public String getCredentialId() { return credentialId; }
    public void setCredentialId(String credentialId) { this.credentialId = credentialId; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public Integer getXpEarned() { return xpEarned; }
    public void setXpEarned(Integer xpEarned) { this.xpEarned = xpEarned; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public Boolean getFeatured() { return featured; }
    public void setFeatured(Boolean featured) { this.featured = featured; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}