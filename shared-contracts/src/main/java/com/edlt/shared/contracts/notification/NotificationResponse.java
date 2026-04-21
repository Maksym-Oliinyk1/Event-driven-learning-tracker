package com.edlt.shared.contracts.notification;

import java.time.Instant;
import java.util.UUID;

public record NotificationResponse(
        UUID notificationId,
        String type,
        String title,
        String body,
        boolean read,
        Instant createdAt
) {
}
