# Architecture Overview

## Service Map

```mermaid
flowchart LR
    Client["Client / Future Gateway"] --> Ingestion["ingestion-service"]
    Ingestion --> KafkaRaw["Kafka: learning.events.raw"]
    KafkaRaw --> Processing["processing-service"]
    Processing --> Postgres["PostgreSQL"]
    Processing --> Redis["Redis"]
    Processing --> KafkaProcessed["Kafka: learning.events.processed"]
    Processing --> KafkaNotifications["Kafka: learning.notifications.triggered"]
    KafkaNotifications --> Notification["notification-service"]
    Analytics["analytics-service"] --> Postgres
    Analytics --> Redis
```

## Service Ownership

The MVP is split by responsibility, not by technical layer:

- `ingestion-service` is the write entry point for learning events.
- `processing-service` is the asynchronous processing core.
- `analytics-service` is the read-side API for dashboards and statistics.
- `notification-service` owns notification triggers and notification reads.

Shared modules stay small and reusable:

- `shared-kernel` contains shared enums, event types, and Kafka topic names.
- `shared-contracts` contains request and response DTOs shared across modules.

## Package Conventions

Each service follows the same internal package shape:

- `api` for HTTP controllers or message listeners
- `application` for use cases and orchestration
- `domain` for business ports and domain objects
- `infrastructure` for adapters and technical integrations

Recommended package root pattern:

- `com.edlt.ingestion`
- `com.edlt.processing`
- `com.edlt.analytics`
- `com.edlt.notification`

That structure keeps transport code, orchestration, and adapters separated without forcing a full hexagonal setup.

## REST Error Response Baseline

All HTTP services should converge on the same error shape so clients can handle failures consistently.

Recommended response fields:

- `timestamp`
- `status`
- `error`
- `message`
- `path`
- `traceId`

Example:

```json
{
  "timestamp": "2026-04-21T18:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed for request body",
  "path": "/api/v1/events",
  "traceId": "8f3d1b1b6c5d4f1b"
}
```

Expected status mapping:

- `400` for validation and malformed input
- `401` for unauthenticated requests
- `403` for forbidden requests
- `404` for missing resources
- `409` for conflict or duplicate state
- `500` for unexpected server errors

Stack traces should stay out of the normal response body.

## Runtime Conventions

- Java target: `21`
- Framework baseline: Spring Boot `3.3.x`
- Local ports should stay service-specific and documented through `server.port`
- `SPRING_PROFILES_ACTIVE` controls environment selection
- `SERVER_PORT` overrides the service port when needed
- App-specific env vars should use upper snake case and map cleanly to `app.*`

Suggested profile names:

- `local`
- `test`
- `prod`

## Current Limitations

This scaffold still does not include:

- JWT auth and authorization
- Flyway migrations
- real persistence repositories
- real Kafka serialization and transport wiring
- OpenAPI generation
- production-ready tests

Those are intentionally left for later stories.

## Next Implementation Sequence

Recommended order for downstream work:

1. auth module or auth service
2. Flyway and PostgreSQL schema
3. real raw event persistence in `ingestion-service`
4. aggregation and idempotency in `processing-service`
5. query persistence and cache in `analytics-service`
6. notification rules and persistence
7. observability, retries, dead-letter handling, and admin endpoints
