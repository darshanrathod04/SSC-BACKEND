package platform.modules.certificate.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * SCC CERTIFICATE ENTITY
 * Issued when an admin approves a skill audit or manually grants a credential.
 */
@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is mandatory")
    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "issuer")
    private String issuer;

    /** Hackathon / Internship / Course / Workshop */
    @Column(name = "category")
    private String category;

    /** ISO date string for simple client compatibility */
    @Column(name = "issue_date")
    private String issueDate;

    @Column(name = "credential_id", unique = true)
    private String credentialId;

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "xp_earned")
    private Integer xpEarned;

    @Column(name = "verified")
    private Boolean verified = true;

    @Column(name = "featured")
    private Boolean featured = false;

    @Column(name = "skills", columnDefinition = "TEXT")
    private String skills;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "published_at", updatable = false)
    private LocalDateTime publishedAt;

    @PrePersist
    protected void onCreate() {
        this.publishedAt = LocalDateTime.now();
        if (this.verified == null) {
            this.verified = true;
        }
        if (this.featured == null) {
            this.featured = false;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
}