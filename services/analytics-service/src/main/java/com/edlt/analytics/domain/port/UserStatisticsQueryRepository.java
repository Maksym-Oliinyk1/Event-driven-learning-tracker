package com.edlt.analytics.domain.port;

import com.edlt.shared.contracts.analytics.DashboardSummaryResponse;
import com.edlt.shared.contracts.analytics.UserEventViewResponse;
import com.edlt.shared.contracts.analytics.UserStatisticsResponse;

import java.util.List;
import java.util.UUID;

public interface UserStatisticsQueryRepository {

    DashboardSummaryResponse dashboard(UUID userId);

    UserStatisticsResponse stats(UUID userId);

    List<UserEventViewResponse> recentEvents(UUID userId);
}

