package platform.modules.notification.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Validated request payload for creating/broadcasting a notification.
 */
public class CreateNotificationRequest {

    @NotBlank(message = "Title is mandatory")
    private String title;

    @NotBlank(message = "Message is mandatory")
    private String message;

    /** Job / Internship / Hackathon / System */
    private String category;

    /** low / medium / high */
    private String priority;

    /** null or omitted = broadcast to everyone */
    private Long recipientId;

    private String actionLabel;
    private String actionRoute;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public Long getRecipientId() { return recipientId; }
    public void setRecipientId(Long recipientId) { this.recipientId = recipientId; }

    public String getActionLabel() { return actionLabel; }
    public void setActionLabel(String actionLabel) { this.actionLabel = actionLabel; }

    public String getActionRoute() { return actionRoute; }
    public void setActionRoute(String actionRoute) { this.actionRoute = actionRoute; }
}