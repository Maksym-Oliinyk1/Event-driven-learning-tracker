package com.edlt.analytics.infrastructure.persistence;

import com.edlt.analytics.domain.port.UserStatisticsQueryRepository;
import com.edlt.shared.contracts.analytics.DashboardSummaryResponse;
import com.edlt.shared.contracts.analytics.UserEventViewResponse;
import com.edlt.shared.contracts.analytics.UserStatisticsResponse;
import com.edlt.shared.kernel.LearningEventType;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class StubUserStatisticsQueryRepository implements UserStatisticsQueryRepository {

    @Override
    public DashboardSummaryResponse dashboard(UUID userId) {
        return new DashboardSummaryResponse(
                userId,
                12,
                3_600,
                82.5,
                4,
                Instant.now()
        );
    }

    @Override
    public UserStatisticsResponse stats(UUID userId) {
        return new UserStatisticsResponse(
                userId,
                3,
                12,
                2,
                7,
                3_600,
                81.0,
                85.71,
                4,
                9,
                Instant.now()
        );
    }

    @Override
    public List<UserEventViewResponse> recentEvents(UUID userId) {
        return List.of(
                new UserEventViewResponse("evt-001", LearningEventType.TASK_COMPLETED, Instant.now(), "web")
        );
    }
}

