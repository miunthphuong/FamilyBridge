package com.familybridge.common.repository;

import com.familybridge.common.entity.Notification;
import com.familybridge.common.entity.Notification.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends PagingAndSortingRepository<Notification, UUID> {
    @Query("SELECT n FROM Notification n WHERE n.userId = ?1 ORDER BY n.sentAt DESC")
    Page<Notification> findByUserIdOrderBySentAtDesc(UUID userId, Pageable pageable);

    @Query("SELECT n FROM Notification n WHERE n.userId = ?1 AND n.isRead = false ORDER BY n.sentAt DESC")
    Page<Notification> findUnreadByUserOrderBySentAtDesc(UUID userId, Pageable pageable);

    @Query("SELECT n FROM Notification n WHERE n.userId = ?1 AND n.type = ?2 ORDER BY n.sentAt DESC")
    Page<Notification> findByUserAndType(UUID userId, NotificationType type, Pageable pageable);

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.userId = ?1 AND n.isRead = false")
    long countUnreadNotificationsForUser(UUID userId);

    @Query("SELECT n FROM Notification n WHERE n.userId = ?1 AND n.sentAt BETWEEN ?2 AND ?3 ORDER BY n.sentAt DESC")
    List<Notification> findNotificationsInDateRange(UUID userId, LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT n FROM Notification n WHERE n.userId = ?1 AND n.isRead = false AND n.sentAt <= ?2")
    List<Notification> findUnreadNotificationsOlderThan(UUID userId, LocalDateTime date);
}
