package com.edlt.notification.infrastructure.kafka;

import com.edlt.notification.application.NotificationFacade;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationTriggerListener {

    private final NotificationFacade notificationFacade;

    public NotificationTriggerListener(NotificationFacade notificationFacade) {
        this.notificationFacade = notificationFacade;
    }

    @KafkaListener(topics = "${app.kafka.notification-topic:learning.notifications.triggered}", groupId = "${spring.application.name}")
    public void onTrigger(String eventId) {
        notificationFacade.createRuleBasedNotification(eventId);
    }
}

