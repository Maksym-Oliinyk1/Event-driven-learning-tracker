package com.edlt.shared.contracts.event;

import com.edlt.shared.kernel.LearningEventType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record LearningEventRequest(
        String eventId,
        @NotNull UUID userId,
        @NotNull LearningEventType eventType,
        @NotNull Instant occurredAt,
        @NotBlank String source,
        @NotBlank String traceId,
        @NotNull @Min(1) Integer version,
        @NotNull Map<String, Object> payload
) {
}

