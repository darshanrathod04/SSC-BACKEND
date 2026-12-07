package platform.modules.notification.service;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.notification.dto.CreateNotificationRequest;
import platform.modules.notification.dto.NotificationResponse;
import platform.modules.notification.entity.Notification;
import platform.modules.notification.repository.NotificationRepository;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private static final List<String> ALLOWED_CATEGORIES =
            Arrays.asList("Job", "Internship", "Hackathon", "System");

    private static final List<String> ALLOWED_PRIORITIES =
            Arrays.asList("low", "medium", "high");

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotifications(Long studentId) {
        return notificationRepository.findAllForStudent(studentId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public NotificationResponse createNotification(CreateNotificationRequest request) {
        Notification notification = new Notification();

        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setCategory(normalize(request.getCategory(), ALLOWED_CATEGORIES, "System"));
        notification.setPriority(normalize(request.getPriority(), ALLOWED_PRIORITIES, "medium"));
        notification.setRecipientId(request.getRecipientId());
        notification.setActionLabel(request.getActionLabel());
        notification.setActionRoute(request.getActionRoute());

        Notification saved = notificationRepository.save(notification);
        log.info("Notification created: '{}' (recipient={})",
                saved.getTitle(), saved.getRecipientId() == null ? "ALL" : saved.getRecipientId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public void markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Notification not found"));
        notification.setRead(true);
        notificationRepository.save(notification);
    }

    @Override
    @Transactional
    public void markAllRead(Long studentId) {
        List<Notification> notifications = notificationRepository.findAllForStudent(studentId);
        notifications.forEach(n -> n.setRead(true));
        notificationRepository.saveAll(notifications);
    }

    // ---------- helpers ----------

    private String normalize(String value, List<String> allowed, String fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        return allowed.stream()
                .filter(option -> option.equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElse(fallback);
    }

    private NotificationResponse toResponse(Notification entity) {
        NotificationResponse response = new NotificationResponse();

        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setMessage(entity.getMessage());
        response.setCategory(entity.getCategory());
        response.setPriority(entity.getPriority());
        response.setRecipientId(entity.getRecipientId());
        response.setActionLabel(entity.getActionLabel());
        response.setActionRoute(entity.getActionRoute());
        response.setRead(Boolean.TRUE.equals(entity.getRead()));
        response.setCreatedAt(
                entity.getCreatedAt() != null ? entity.getCreatedAt().toString() : null);

        return response;
    }
}