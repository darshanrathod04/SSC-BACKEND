package platform.modules.application.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * SCC APPLICATION ENTITY
 * Tracks a student's application to an internship/job posting.
 */
@Entity
@Table(name = "applications")
public class Application {

    /** Canonical statuses for the tracking pipeline. */
    public static final String APPLIED = "Applied";
    public static final String UNDER_REVIEW = "Under Review";
    public static final String SHORTLISTED = "Shortlisted";
    public static final String INTERVIEW = "Interview";
    public static final String REJECTED = "Rejected";
    public static final String ACCEPTED = "Accepted";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student id is mandatory")
    @Column(name = "student_id", nullable = false)
    private Long studentId;

    /** Internship / Job */
    @Column(name = "opportunity_type")
    private String opportunityType;

    @Column(name = "opportunity_id")
    private Long opportunityId;

    @Column(name = "title")
    private String title;

    @Column(name = "company")
    private String company;

    @Column(name = "location")
    private String location;

    @Column(name = "status")
    private String status = APPLIED;

    @Column(name = "applied_at", updatable = false)
    private LocalDateTime appliedAt;

    @Column(name = "last_updated_at")
    private LocalDateTime lastUpdatedAt;

    @PrePersist
    protected void onCreate() {
        this.appliedAt = LocalDateTime.now();
        this.lastUpdatedAt = this.appliedAt;
        if (this.status == null) {
            this.status = APPLIED;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getOpportunityType() { return opportunityType; }
    public void setOpportunityType(String opportunityType) { this.opportunityType = opportunityType; }

    public Long getOpportunityId() { return opportunityId; }
    public void setOpportunityId(Long opportunityId) { this.opportunityId = opportunityId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public LocalDateTime getLastUpdatedAt() { return lastUpdatedAt; }
}