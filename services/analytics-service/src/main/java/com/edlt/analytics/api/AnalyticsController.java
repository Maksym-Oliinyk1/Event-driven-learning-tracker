package com.edlt.analytics.api;

import com.edlt.analytics.application.AnalyticsQueryService;
import com.edlt.shared.contracts.analytics.DashboardSummaryResponse;
import com.edlt.shared.contracts.analytics.UserEventViewResponse;
import com.edlt.shared.contracts.analytics.UserStatisticsResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class AnalyticsController {

    private static final UUID FALLBACK_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final AnalyticsQueryService analyticsQueryService;

    public AnalyticsController(AnalyticsQueryService analyticsQueryService) {
        this.analyticsQueryService = analyticsQueryService;
    }

    @GetMapping("/me/dashboard")
    public DashboardSummaryResponse dashboard(
            @RequestHeader(name = "X-User-Id", required = false) UUID userId
    ) {
        return analyticsQueryService.dashboard(userId == null ? FALLBACK_USER_ID : userId);
    }

    @GetMapping("/{userId}/stats")
    public UserStatisticsResponse stats(@PathVariable UUID userId) {
        return analyticsQueryService.stats(userId);
    }

    @GetMapping("/{userId}/events")
    public List<UserEventViewResponse> events(@PathVariable UUID userId) {
        return analyticsQueryService.recentEvents(userId);
    }
}

