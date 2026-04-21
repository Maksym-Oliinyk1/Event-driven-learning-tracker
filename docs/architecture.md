# Architecture Overview

## Service map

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

## Why this baseline shape

Цей каркас свідомо розділяє систему на write-side та read-side вже з першого коміту:

- `ingestion-service` є entry point для вхідних подій
- `processing-service` є асинхронним ядром обробки
- `analytics-service` відповідає тільки за читання
- `notification-service` відповідає тільки за правила сповіщень та їх читання

Таке розділення спрощує подальший ріст:

- ingestion та analytics можна масштабувати як stateless web apps
- processing можна масштабувати через Kafka consumer group
- notification rules можна еволюціонувати окремо від analytics

## Internal package layout

Кожен сервіс має однакову внутрішню структуру:

- `api` — HTTP controllers або message listeners
- `application` — orchestration/use cases
- `domain` — бізнес-порти та доменні абстракції
- `infrastructure` — технічні реалізації портів

Це не повна hexagonal архітектура, але достатньо clean-ish, щоб:

- не змішувати HTTP/Kafka/JPA-код із бізнес-логікою
- не виростити `god service`
- спокійно замінювати stub/logging adapters на реальні інтеграції

## Current limitations of this scaffold

У поточному базовому каркасі ще немає:

- JWT authentication / authorization
- Flyway migrations
- JPA entities and repositories
- Redis caching implementation
- real Kafka producer/consumer serialization config
- OpenAPI config
- tests
- Kubernetes manifests

## Next implementation sequence

Рекомендований порядок розбудови:

1. `auth` модуль або окремий auth-service
2. Flyway + PostgreSQL schema
3. реальний raw event persistence в `ingestion-service`
4. aggregation + idempotency persistence в `processing-service`
5. query persistence + cache в `analytics-service`
6. notification rules + persistence
7. observability, retries, DLT, admin API

