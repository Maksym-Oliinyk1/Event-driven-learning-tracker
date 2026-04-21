package com.edlt.notification.domain.port;

import com.edlt.shared.contracts.notification.NotificationResponse;

import java.util.List;
import java.util.UUID;

public interface NotificationRepository {

    List<NotificationResponse> findByUserId(UUID userId);

    void markAsRead(UUID userId, UUID notificationId);

    void createPlaceholder(String eventId);
}

