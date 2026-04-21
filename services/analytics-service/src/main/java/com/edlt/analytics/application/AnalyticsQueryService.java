package com.edlt.analytics.application;

import com.edlt.analytics.domain.port.UserStatisticsQueryRepository;
import com.edlt.shared.contracts.analytics.DashboardSummaryResponse;
import com.edlt.shared.contracts.analytics.UserEventViewResponse;
import com.edlt.shared.contracts.analytics.UserStatisticsResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AnalyticsQueryService {

    private final UserStatisticsQueryRepository repository;

    public AnalyticsQueryService(UserStatisticsQueryRepository repository) {
        this.repository = repository;
    }

    public DashboardSummaryResponse dashboard(UUID userId) {
        return repository.dashboard(userId);
    }

    public UserStatisticsResponse stats(UUID userId) {
        return repository.stats(userId);
    }

    public List<UserEventViewResponse> recentEvents(UUID userId) {
        return repository.recentEvents(userId);
    }
}

