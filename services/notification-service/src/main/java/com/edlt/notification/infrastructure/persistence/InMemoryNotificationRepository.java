package com.edlt.notification.infrastructure.persistence;

import com.edlt.notification.domain.port.NotificationRepository;
import com.edlt.shared.contracts.notification.NotificationResponse;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class InMemoryNotificationRepository implements NotificationRepository {

    private final List<StoredNotification> notifications = new CopyOnWriteArrayList<>();

    @Override
    public List<NotificationResponse> findByUserId(UUID userId) {
        List<NotificationResponse> result = new ArrayList<>();
        for (StoredNotification notification : notifications) {
            if (notification.userId().equals(userId)) {
                result.add(new NotificationResponse(
                        notification.notificationId(),
                        notification.type(),
                        notification.title(),
                        notification.body(),
                        notification.read(),
                        notification.createdAt()
                ));
            }
        }
        return result;
    }

    @Override
    public void markAsRead(UUID userId, UUID notificationId) {
        for (int i = 0; i < notifications.size(); i++) {
            StoredNotification current = notifications.get(i);
            if (current.userId().equals(userId) && current.notificationId().equals(notificationId)) {
                notifications.set(i, current.withRead(true));
            }
        }
    }

    @Override
    public void createPlaceholder(String eventId) {
        notifications.add(new StoredNotification(
                UUID.fromString("00000000-0000-0000-0000-000000000001"),
                UUID.randomUUID(),
                "RULE_TRIGGERED",
                "Notification placeholder",
                "Generated from event " + eventId,
                false,
                Instant.now()
        ));
    }

    private record StoredNotification(
            UUID userId,
            UUID notificationId,
            String type,
            String title,
            String body,
            boolean read,
            Instant createdAt
    ) {
        private StoredNotification withRead(boolean newRead) {
            return new StoredNotification(userId, notificationId, type, title, body, newRead, createdAt);
        }
    }
}

