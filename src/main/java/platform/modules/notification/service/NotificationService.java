package platform.modules.notification.service;

import java.util.List;

import platform.modules.notification.dto.CreateNotificationRequest;
import platform.modules.notification.dto.NotificationResponse;

/**
 * Notification module contract. Controllers depend on this interface only.
 */
public interface NotificationService {

    List<NotificationResponse> getNotifications(Long studentId);

    NotificationResponse createNotification(CreateNotificationRequest request);

    void markAsRead(Long id);

    void markAllRead(Long studentId);
}