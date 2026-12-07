package platform.modules.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Validated request payload when a student applies to an opportunity.
 */
public class CreateApplicationRequest {

    @NotNull(message = "Student id is mandatory")
    private Long studentId;

    /** Internship / Job */
    @NotBlank(message = "Opportunity type is mandatory")
    private String opportunityType;

    @NotNull(message = "Opportunity id is mandatory")
    private Long opportunityId;

    @NotBlank(message = "Title is mandatory")
    private String title;

    @NotBlank(message = "Company is mandatory")
    private String company;

    private String location;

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
}