# Event-driven Learning Tracker

Базовий каркас backend-системи для збору, обробки та читання навчальних подій у near real-time режимі.

На цьому етапі репозиторій закладає саме архітектурний фундамент:

- `Maven multi-module` монорепо
- окремі deployable сервіси
- shared-модулі для спільних контрактів
- clean-ish package structure: `api / application / domain / infrastructure`
- базову локальну інфраструктуру через Docker Compose

## Структура

```text
.
|- shared-kernel
|- shared-contracts
|- services
|  |- ingestion-service
|  |- processing-service
|  |- analytics-service
|  \- notification-service
|- docker
|- ops
|  \- prometheus
\- docs
```

## Сервіси

### `ingestion-service`
- вхідна REST-точка для `POST /api/v1/events`
- синхронна валідація запиту
- нормалізація події
- делегування збереження raw-event та публікації в Kafka через порти

### `processing-service`
- фонова обробка Kafka-повідомлень
- точка для idempotency / aggregation / persistence
- підготовка до генерації secondary events

### `analytics-service`
- read-side API
- `GET /api/v1/users/me/dashboard`
- `GET /api/v1/users/{userId}/stats`
- `GET /api/v1/users/{userId}/events`

### `notification-service`
- споживання secondary events
- read/update API для сповіщень
- підготовка до rules engine для notification triggers

## Shared-модулі

### `shared-kernel`
- enum-и ролей та типів подій
- Kafka topic names

### `shared-contracts`
- REST/Kafka DTO-контракти

## Локальний запуск інфраструктури

```bash
docker compose up -d
```

Сервіси інфраструктури:

- PostgreSQL
- Redis
- Kafka
- Kafka UI
- Prometheus
- Grafana

## Збірка

У `pom.xml` проєкт уже закладений під `Java 21`, як у техспеці.

На поточній машині під час створення каркаса був доступний `Java 17`, тому повну локальну збірку я не валідував. Для реального запуску сервісів потрібен JDK 21.

## Документація

- Архітектурний опис: [docs/architecture.md](/C:/Users/Maksym/IdeaProjects/Event-driven-learning-tracker/docs/architecture.md)
- Інфраструктурний Dockerfile: [docker/service.Dockerfile](/C:/Users/Maksym/IdeaProjects/Event-driven-learning-tracker/docker/service.Dockerfile)
- Prometheus config: [ops/prometheus/prometheus.yml](/C:/Users/Maksym/IdeaProjects/Event-driven-learning-tracker/ops/prometheus/prometheus.yml)

## Що далі

Найближчий логічний крок після цього каркаса:

1. додати `auth` модуль або окремий auth-service
2. підключити Flyway та PostgreSQL persistence
3. додати реальні Kafka producer/consumer конфігурації
4. реалізувати aggregation logic у `processing-service`
5. додати unit та integration tests

