package platform.modules.placement.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Validated request payload for publishing an internship.
 */
public class CreateInternshipRequest {

    @NotBlank(message = "Title is mandatory")
    private String title;

    @NotBlank(message = "Company is mandatory")
    private String company;

    private String location;
    private String duration;

    /** Comma-separated string, as the organizer form sends it. */
    private String skills;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
}