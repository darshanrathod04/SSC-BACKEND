package platform.modules.job.dto;

import java.util.List;

/**
 * API response shape for a job listing.
 *
 * Designed to mirror the mobile app's `Job` type so clients need minimal
 * mapping: list columns become arrays, the salary label and "posted" text are
 * computed server-side. Client-only fields (`saved`, `match`) are intentionally
 * not part of the API contract.
 */
public class JobResponse {

    private Long id;
    private String title;
    private String company;
    private String location;
    private String workMode;
    private String type;
    private String experience;
    private String salary;
    private Long salaryMin;
    private Long salaryMax;
    private List<String> skills;
    private String posted;
    private long postedDays;
    private String category;
    private String description;
    private boolean featured;
    private List<String> responsibilities;
    private List<String> qualifications;
    private List<String> benefits;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getWorkMode() { return workMode; }
    public void setWorkMode(String workMode) { this.workMode = workMode; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public Long getSalaryMin() { return salaryMin; }
    public void setSalaryMin(Long salaryMin) { this.salaryMin = salaryMin; }

    public Long getSalaryMax() { return salaryMax; }
    public void setSalaryMax(Long salaryMax) { this.salaryMax = salaryMax; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public String getPosted() { return posted; }
    public void setPosted(String posted) { this.posted = posted; }

    public long getPostedDays() { return postedDays; }
    public void setPostedDays(long postedDays) { this.postedDays = postedDays; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isFeatured() { return featured; }
    public void setFeatured(boolean featured) { this.featured = featured; }

    public List<String> getResponsibilities() { return responsibilities; }
    public void setResponsibilities(List<String> responsibilities) { this.responsibilities = responsibilities; }

    public List<String> getQualifications() { return qualifications; }
    public void setQualifications(List<String> qualifications) { this.qualifications = qualifications; }

    public List<String> getBenefits() { return benefits; }
    public void setBenefits(List<String> benefits) { this.benefits = benefits; }
}