package com.edlt.shared.contracts.analytics;

import java.time.Instant;
import java.util.UUID;

public record UserStatisticsResponse(
        UUID userId,
        long totalSessions,
        long totalTasksCompleted,
        long totalTasksFailed,
        long totalLessonsViewed,
        long totalTimeSpentSeconds,
        double averageScore,
        double successRate,
        long currentStreakDays,
        long longestStreakDays,
        Instant lastActivityAt
) {
}

