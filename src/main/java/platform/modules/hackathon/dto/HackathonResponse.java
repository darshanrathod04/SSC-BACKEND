package platform.modules.hackathon.dto;

import java.util.List;

/**
 * API response shape for a hackathon.
 * Mirrors the mobile app's `Hackathon` type; status is computed server-side
 * from registrationDeadline. Client-only fields (participants, match) are
 * intentionally excluded from the contract.
 */
public class HackathonResponse {

    private Long id;
    private String title;
    private String organizer;
    private String location;
    private String mode;
    /** Open / Closing Soon / Closed - derived from registrationDeadline */
    private String status;
    private String startDate;
    private String endDate;
    private String registrationDeadline;
    private long deadlineDays;
    private Integer maxTeamSize;
    private String prizePool;
    private String category;
    private List<String> tracks;
    private List<String> skills;
    private String description;
    private List<String> eligibility;
    private List<String> rules;
    private List<String> judgingCriteria;
    private List<String> prizes;
    private List<String> benefits;
    private boolean featured;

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

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getRegistrationDeadline() { return registrationDeadline; }
    public void setRegistrationDeadline(String registrationDeadline) { this.registrationDeadline = registrationDeadline; }

    public long getDeadlineDays() { return deadlineDays; }
    public void setDeadlineDays(long deadlineDays) { this.deadlineDays = deadlineDays; }

    public Integer getMaxTeamSize() { return maxTeamSize; }
    public void setMaxTeamSize(Integer maxTeamSize) { this.maxTeamSize = maxTeamSize; }

    public String getPrizePool() { return prizePool; }
    public void setPrizePool(String prizePool) { this.prizePool = prizePool; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<String> getTracks() { return tracks; }
    public void setTracks(List<String> tracks) { this.tracks = tracks; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getEligibility() { return eligibility; }
    public void setEligibility(List<String> eligibility) { this.eligibility = eligibility; }

    public List<String> getRules() { return rules; }
    public void setRules(List<String> rules) { this.rules = rules; }

    public List<String> getJudgingCriteria() { return judgingCriteria; }
    public void setJudgingCriteria(List<String> judgingCriteria) { this.judgingCriteria = judgingCriteria; }

    public List<String> getPrizes() { return prizes; }
    public void setPrizes(List<String> prizes) { this.prizes = prizes; }

    public List<String> getBenefits() { return benefits; }
    public void setBenefits(List<String> benefits) { this.benefits = benefits; }

    public boolean isFeatured() { return featured; }
    public void setFeatured(boolean featured) { this.featured = featured; }
}