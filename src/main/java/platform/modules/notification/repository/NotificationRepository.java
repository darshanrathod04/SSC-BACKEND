package platform.modules.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import platform.modules.notification.entity.Notification;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    /**
     * Everything addressed to a specific student plus all broadcasts,
     * newest first.
     */
    @Query("""
           SELECT n FROM Notification n
           WHERE n.recipientId IS NULL OR n.recipientId = :studentId
           ORDER BY n.createdAt DESC
           """)
    List<Notification> findAllForStudent(@Param("studentId") Long studentId);

    List<Notification> findByRecipientIdOrRecipientIdIsNullOrderByCreatedAtDesc(Long recipientId);
}