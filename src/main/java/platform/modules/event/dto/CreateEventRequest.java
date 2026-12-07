package platform.modules.event.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Validated request payload for publishing an event.
 */
public class CreateEventRequest {

    @NotBlank(message = "Title is mandatory")
    private String title;

    @NotBlank(message = "Organizer is mandatory")
    private String organizer;

    @NotBlank(message = "Date is mandatory")
    private String date;

    @NotBlank(message = "Mode is mandatory")
    private String mode;

    private String eligibility;
    private String registrationLink;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getOrganizer() { return organizer; }
    public void setOrganizer(String organizer) { this.organizer = organizer; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getEligibility() { return eligibility; }
    public void setEligibility(String eligibility) { this.eligibility = eligibility; }

    public String getRegistrationLink() { return registrationLink; }
    public void setRegistrationLink(String registrationLink) { this.registrationLink = registrationLink; }
}