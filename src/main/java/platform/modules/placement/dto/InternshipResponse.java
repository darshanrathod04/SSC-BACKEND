package platform.modules.placement.dto;

import java.time.LocalDateTime;

/**
 * API response shape for an internship listing.
 * Keys match the legacy entity serialization (title/company/location/duration/
 * skills/publishedAt) so existing website and mobile consumers keep working;
 * "skills" is now always a clean array.
 */
public class InternshipResponse {

    private Long id;
    private String title;
    private String company;
    private String location;
    private String duration;
    private java.util.List<String> skills;
    private LocalDateTime publishedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public java.util.List<String> getSkills() { return skills; }
    public void setSkills(java.util.List<String> skills) { this.skills = skills; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }
}