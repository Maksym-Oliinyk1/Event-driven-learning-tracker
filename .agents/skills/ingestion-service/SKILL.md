---
name: ingestion-service
description: Use for event ingestion, request validation, raw event persistence, event metadata population, and Kafka publishing to raw topics. Do not use for downstream aggregate updates.
---

Work only in ingestion-service and directly related shared contracts.
Implement or modify event intake endpoints, request DTO validation, eventId assignment when applicable, occurredAt handling, source metadata, traceId propagation, and raw event persistence.
Publish accepted events to the raw Kafka topic defined by the technical specification.
Return correct HTTP semantics, especially 202 Accepted for successful ingestion.
Do not implement aggregation or notification logic here.
Add endpoint tests and integration tests for persistence and Kafka publishing.
Flag any contract drift with processing-service.
