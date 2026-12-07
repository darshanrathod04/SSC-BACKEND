package platform.modules.notification.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * SCC NOTIFICATION ENTITY
 * recipientId = null  -> broadcast to everyone
 * recipientId = set   -> personal notification for that student
 */
@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is mandatory")
    @Column(name = "title", nullable = false)
    private String title;

    @NotBlank(message = "Message is mandatory")
    @Column(name = "message", columnDefinition = "TEXT", nullable = false)
    private String message;

    /** Job / Internship / Hackathon / System */
    @Column(name = "category")
    private String category;

    /** low / medium / high */
    @Column(name = "priority")
    private String priority;

    @Column(name = "recipient_id")
    private Long recipientId;

    @Column(name = "action_label")
    private String actionLabel;

    @Column(name = "action_route")
    private String actionRoute;

    @Column(name = "is_read", nullable = false)
    private Boolean read = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.read == null) {
            this.read = false;
        }
        if (this.priority == null) {
            this.priority = "medium";
        }
        if (this.category == null) {
            this.category = "System";
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public Boolean getRead() { return read; }
    public void setRead(Boolean read) { this.read = read; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}