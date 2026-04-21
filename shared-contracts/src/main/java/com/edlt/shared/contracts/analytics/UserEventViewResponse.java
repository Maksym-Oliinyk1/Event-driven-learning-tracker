package com.edlt.shared.contracts.analytics;

import com.edlt.shared.kernel.LearningEventType;

import java.time.Instant;

public record UserEventViewResponse(
        String eventId,
        LearningEventType eventType,
        Instant occurredAt,
        String source
) {
}

