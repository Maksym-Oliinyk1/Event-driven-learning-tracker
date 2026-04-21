# Event-driven Learning Tracker

Event-driven Learning Tracker is a backend scaffold for collecting, processing, and reading student learning events in near real time.

This repository currently defines the MVP foundation, not the full product. The goal is to keep the codebase ready for downstream stories by nailing the repo structure, service boundaries, and shared conventions early.

## MVP Scope

- `ingestion-service` accepts incoming learning events and publishes raw events.
- `processing-service` consumes raw events, applies idempotent processing, and prepares derived state.
- `analytics-service` serves read-only dashboards and user statistics.
- `notification-service` reacts to secondary events and serves notification read/update flows.
- `shared-kernel` holds shared enums and topic names.
- `shared-contracts` holds DTOs used across service boundaries.

Out of scope for this foundation issue:

- authentication and authorization flows
- durable persistence and migrations
- real Kafka producer/consumer wiring
- analytics aggregation logic
- notification rules engine implementation

## Repo Layout

```text
.
|-- shared-kernel
|-- shared-contracts
|-- services
|   |-- ingestion-service
|   |-- processing-service
|   |-- analytics-service
|   `-- notification-service
|-- docker
|-- docs
`-- ops
```

## Quick Start

```bash
docker compose up -d
```

The local stack provides PostgreSQL, Redis, Kafka, Kafka UI, Prometheus, and Grafana.

## Build And Test

- Build all modules: `mvn clean verify`
- Run tests: `mvn test`
- Package a service: `mvn -pl services/ingestion-service -am package`

The project targets Java 21 and Spring Boot 3.3.x. Local execution currently needs a JDK 21 toolchain.

## Documentation

- Architecture overview: [docs/architecture.md](docs/architecture.md)
- Engineering conventions: [docs/conventions.md](docs/conventions.md)
- Service Dockerfile: [docker/service.Dockerfile](docker/service.Dockerfile)
- Prometheus config: [ops/prometheus/prometheus.yml](ops/prometheus/prometheus.yml)

## Next Steps

The next implementation work should build on this foundation in the order below:

1. auth module or auth service
2. durable persistence and migrations
3. real Kafka wiring
4. processing aggregation and idempotency
5. analytics read models and cache
6. notification rules and persistence
7. tests, observability hardening, and operational polish
