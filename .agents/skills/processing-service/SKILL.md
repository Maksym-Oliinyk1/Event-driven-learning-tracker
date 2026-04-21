---
name: processing-service
description: Use for Kafka consumption, idempotency, aggregate updates, processed_events tracking, retry handling, dead-letter logic, and derived domain events. Do not use for auth or dashboard read APIs.
---

Work only in processing-service and directly related shared contracts.
Consume messages from the raw Kafka topic.
Preserve eventId idempotency using processed_events or an equivalent explicit mechanism.
Update user statistics and related aggregate records deterministically.
Preserve traceId propagation in logs and downstream events.
Implement retry behavior and dead-letter handling consistent with the technical specification.
Do not add synchronous coupling to analytics-service or notification-service unless explicitly required by the architecture.
Add unit and integration tests for duplicate delivery, aggregation correctness, and failure handling.
Flag any cross-service contract drift immediately.
