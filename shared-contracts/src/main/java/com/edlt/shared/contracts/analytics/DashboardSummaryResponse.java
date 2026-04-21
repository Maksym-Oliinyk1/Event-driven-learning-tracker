package com.edlt.shared.contracts.analytics;

import java.time.Instant;
import java.util.UUID;

public record DashboardSummaryResponse(
        UUID userId,
        long totalTasksCompleted,
        long totalTimeSpentSeconds,
        double successRate,
        long currentStreakDays,
        Instant lastActivityAt
) {
}

