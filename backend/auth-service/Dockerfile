# Multi-stage Docker build for FamilyBridge Auth Service

# Stage 1: Build stage
FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

# Copy parent POM and settings
COPY backend/pom.xml .
COPY backend/common ./common
COPY backend/auth-service ./auth-service

# Build the auth service
RUN mvn clean package -DskipTests -pl auth-service -am

# Stage 2: Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Create non-root user for security
RUN addgroup -g 1001 appuser && \
    adduser -D -u 1001 -G appuser appuser

# Copy JAR from builder stage
COPY --from=builder /build/auth-service/target/auth-service-*.jar app.jar

# Set ownership
RUN chown appuser:appuser /app

# Switch to non-root user
USER appuser

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD wget --quiet --tries=1 --spider http://localhost:8081/api/auth/health || exit 1

# Expose port
EXPOSE 8081

# Run the application
ENTRYPOINT ["java", "-Xmx512m", "-Xms256m", "-XX:+UseG1GC", "-jar", "app.jar"]
CMD ["--spring.profiles.active=docker"]
