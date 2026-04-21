FROM maven:3.9.9-eclipse-temurin-21 AS builder

ARG SERVICE_PATH
ARG SERVICE_ARTIFACT

WORKDIR /workspace

COPY pom.xml pom.xml
COPY shared-kernel/pom.xml shared-kernel/pom.xml
COPY shared-contracts/pom.xml shared-contracts/pom.xml
COPY services/ingestion-service/pom.xml services/ingestion-service/pom.xml
COPY services/processing-service/pom.xml services/processing-service/pom.xml
COPY services/analytics-service/pom.xml services/analytics-service/pom.xml
COPY services/notification-service/pom.xml services/notification-service/pom.xml

COPY shared-kernel/src shared-kernel/src
COPY shared-contracts/src shared-contracts/src
COPY ${SERVICE_PATH}/src ${SERVICE_PATH}/src

RUN mvn -pl ${SERVICE_PATH} -am -DskipTests package

FROM eclipse-temurin:21-jre

ARG SERVICE_PATH
ARG SERVICE_ARTIFACT

WORKDIR /app

COPY --from=builder /workspace/${SERVICE_PATH}/target/${SERVICE_ARTIFACT}-0.1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]

