package platform.modules.hackathon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * SCC HACKATHON ENTITY
 * List-style content stored as newline-separated TEXT columns; the DTO layer
 * converts them into arrays for the clients.
 */
@Entity
@Table(name = "hackathons")
public class Hackathon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is mandatory")
    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "organizer")
    private String organizer;

    @Column(name = "location")
    private String location;

    /** Online / Offline / Hybrid */
    @Column(name = "mode")
    private String mode;

    @Column(name = "category")
    private String category;

    /** ISO date-time strings keep client compatibility simple */
    @Column(name = "start_date")
    private String startDate;

    @Column(name = "end_date")
    private String endDate;

    @Column(name = "registration_deadline")
    private String registrationDeadline;

    @Column(name = "max_team_size")
    private Integer maxTeamSize;

    @Column(name = "prize_pool")
    private String prizePool;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "tracks", columnDefinition = "TEXT")
    private String tracks;

    @Column(name = "skills", columnDefinition = "TEXT")
    private String skills;

    @Column(name = "eligibility", columnDefinition = "TEXT")
    private String eligibility;

    @Column(name = "rules", columnDefinition = "TEXT")
    private String rules;

    @Column(name = "judging_criteria", columnDefinition = "TEXT")
    private String judgingCriteria;

    @Column(name = "prizes", columnDefinition = "TEXT")
    private String prizes;

    @Column(name = "benefits", columnDefinition = "TEXT")
    private String benefits;

    @Column(name = "featured")
    private Boolean featured = false;

    @Column(name = "published_at", updatable = false)
    private LocalDateTime publishedAt;

    @PrePersist
    protected void onCreate() {
        this.publishedAt = LocalDateTime.now();
        if (this.featured == null) {
            this.featured = false;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getOrganizer() { return organizer; }
    public void setOrganizer(String organizer) { this.organizer = organizer; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getRegistrationDeadline() { return registrationDeadline; }
    public void setRegistrationDeadline(String registrationDeadline) { this.registrationDeadline = registrationDeadline; }

    public Integer getMaxTeamSize() { return maxTeamSize; }
    public void setMaxTeamSize(Integer maxTeamSize) { this.maxTeamSize = maxTeamSize; }

    public String getPrizePool() { return prizePool; }
    public void setPrizePool(String prizePool) { this.prizePool = prizePool; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTracks() { return tracks; }
    public void setTracks(String tracks) { this.tracks = tracks; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getEligibility() { return eligibility; }
    public void setEligibility(String eligibility) { this.eligibility = eligibility; }

    public String getRules() { return rules; }
    public void setRules(String rules) { this.rules = rules; }

    public String getJudgingCriteria() { return judgingCriteria; }
    public void setJudgingCriteria(String judgingCriteria) { this.judgingCriteria = judgingCriteria; }

    public String getPrizes() { return prizes; }
    public void setPrizes(String prizes) { this.prizes = prizes; }

    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }

    public Boolean getFeatured() { return featured; }
    public void setFeatured(Boolean featured) { this.featured = featured; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
}