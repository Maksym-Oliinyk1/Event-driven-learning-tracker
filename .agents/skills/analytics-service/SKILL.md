---
name: analytics-service
description: Use for dashboard, user statistics, event history read APIs, pagination, filtering, and Redis-backed read optimization. Do not use for event consumption or authentication implementation.
---

Work only in analytics-service and directly related shared read contracts.
Implement or modify dashboard summary, user statistics, and event history endpoints.
Preserve authorization boundaries for USER and ADMIN access.
Use Redis only as a cache, never as the source of truth.
Respect pagination, sorting, filtering, and hot-path optimization requirements.
When changing cached data flows, define invalidation behavior explicitly.
Add tests for read APIs, filtering, pagination, authorization, and cache behavior.
Flag any mismatch with processing-service persistence models.
