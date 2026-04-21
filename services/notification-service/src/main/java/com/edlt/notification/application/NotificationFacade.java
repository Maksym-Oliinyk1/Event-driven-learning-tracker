package com.edlt.notification.application;

import com.edlt.notification.domain.port.NotificationRepository;
import com.edlt.shared.contracts.notification.NotificationResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationFacade {

    private final NotificationRepository notificationRepository;

    public NotificationFacade(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<NotificationResponse> listForUser(UUID userId) {
        return notificationRepository.findByUserId(userId);
    }

    public void markAsRead(UUID userId, UUID notificationId) {
        notificationRepository.markAsRead(userId, notificationId);
    }

    public void createRuleBasedNotification(String eventId) {
        notificationRepository.createPlaceholder(eventId);
    }
}

