package platform.modules.event.dto;

/**
 * API response shape for an event/conclave.
 * Replaces raw entity serialization - the registered-students collection is no
 * longer leaked in listings (it is fetched separately via /{id}/students).
 */
public class EventResponse {

    private Long id;
    private String title;
    private String organizer;
    private String date;
    private String mode;
    private String eligibility;
    private String registrationLink;
    private int registrantCount;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public int getRegistrantCount() { return registrantCount; }
    public void setRegistrantCount(int registrantCount) { this.registrantCount = registrantCount; }
}