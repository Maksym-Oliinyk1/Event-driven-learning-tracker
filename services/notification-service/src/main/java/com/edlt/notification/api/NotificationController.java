package com.edlt.notification.api;

import com.edlt.notification.application.NotificationFacade;
import com.edlt.shared.contracts.notification.NotificationResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users/me/notifications")
public class NotificationController {

    private static final UUID FALLBACK_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final NotificationFacade notificationFacade;

    public NotificationController(NotificationFacade notificationFacade) {
        this.notificationFacade = notificationFacade;
    }

    @GetMapping
    public List<NotificationResponse> list(
            @RequestHeader(name = "X-User-Id", required = false) UUID userId
    ) {
        return notificationFacade.listForUser(userId == null ? FALLBACK_USER_ID : userId);
    }

    @PatchMapping("/{notificationId}/read")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void markAsRead(
            @PathVariable UUID notificationId,
            @RequestHeader(name = "X-User-Id", required = false) UUID userId
    ) {
        notificationFacade.markAsRead(userId == null ? FALLBACK_USER_ID : userId, notificationId);
    }
}

