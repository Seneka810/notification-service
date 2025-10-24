FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /build
COPY . .
RUN ./mvnw -q -DskipTests package

FROM openjdk:21-jdk-slim

WORKDIR /app

COPY --from=builder /build/target/notification-service-0.0.1-SNAPSHOT.jar /app/notification-service.jar

ENV APP_DEBUG_SETTING "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:8000"

EXPOSE 8080 8443 8000

CMD ["java", "-jar", "notification-service.jar"]