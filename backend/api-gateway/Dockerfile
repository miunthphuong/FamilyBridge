FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

COPY backend/pom.xml .
COPY backend/common ./common
COPY backend/api-gateway ./api-gateway

RUN mvn clean package -DskipTests -pl api-gateway -am

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -g 1001 appuser && adduser -D -u 1001 -G appuser appuser
COPY --from=builder /build/api-gateway/target/api-gateway-*.jar app.jar
RUN chown appuser:appuser /app
USER appuser
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 CMD wget --quiet --tries=1 --spider http://localhost:8080 || exit 1
EXPOSE 8080
ENTRYPOINT ["java", "-Xmx512m", "-Xms256m", "-XX:+UseG1GC", "-jar", "app.jar"]
