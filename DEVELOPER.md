# FamilyBridge Developer Setup Guide

## Prerequisites

- **Java 21**: Download from [Eclipse Temurin](https://adoptium.net/)
- **Maven 3.9+**: Download from [Apache Maven](https://maven.apache.org/)
- **Docker & Docker Compose**: Download from [Docker](https://www.docker.com/)
- **PostgreSQL 16** (optional if using Docker): [PostgreSQL](https://www.postgresql.org/)
- **Git**: [Git SCM](https://git-scm.com/)

## Quick Start

### 1. Setup Local Infrastructure

Start all required services using Docker Compose:

```bash
docker-compose up -d
```

This will start:
- PostgreSQL 16 on port 5432
- Redis 7 on port 6379
- RabbitMQ 3.12 on port 5672 (management UI on 15672)
- MinIO (S3-compatible storage) on port 9000

### 2. Verify Java Setup

```bash
java -version
mvn -version
```

### 3. Build the Project

```bash
cd backend
mvn clean install
```

This will:
- Build the common module
- Build all 9 microservices
- Download all dependencies
- Run unit tests

### 4. Run Individual Microservices

Each service can be run independently:

**Auth Service** (Port 8081)
```bash
cd backend/auth-service
mvn spring-boot:run
```

**User Service** (Port 8082)
```bash
cd backend/user-service
mvn spring-boot:run
```

**Family Service** (Port 8083)
```bash
cd backend/family-service
mvn spring-boot:run
```

### 5. Access Swagger Documentation

Once a service is running, access its API documentation:
- Auth Service: http://localhost:8081/api/auth/swagger-ui.html
- User Service: http://localhost:8082/api/users/swagger-ui.html

### 6. Run Tests

Run all tests:
```bash
mvn test
```

Run tests for a specific service:
```bash
cd backend/auth-service
mvn test
```

## Database Setup

### Initialize Database

The Flyway migrations will automatically run on service startup. To manually run migrations:

```bash
mvn flyway:migrate -pl database
```

### Access PostgreSQL

```bash
docker exec -it familybridge-postgres psql -U familybridge_user -d familybridge_db
```

Common PostgreSQL commands:
```sql
\dt                 -- List all tables
\d users            -- Describe users table
SELECT * FROM users; -- Query users
```

## Configuration

### Environment Variables

Create a `.env` file in the project root:

```env
# Database
DB_URL=jdbc:postgresql://localhost:5432/familybridge_db
DB_USER=familybridge_user
DB_PASSWORD=familybridge_password

# JWT
JWT_SECRET=your-secret-key-generate-secure-key-for-production
JWT_EXPIRATION=900000

# AWS (for S3 and Rekognition)
AWS_ACCESS_KEY_ID=your-aws-access-key
AWS_SECRET_ACCESS_KEY=your-aws-secret-key
AWS_REGION=us-east-1

# Claude AI
ANTHROPIC_API_KEY=your-anthropic-api-key

# Pinecone Vector DB
PINECONE_API_KEY=your-pinecone-api-key

# Firebase
FIREBASE_PROJECT_ID=your-firebase-project
```

### application.properties

Service-specific properties are in `src/main/resources/application-{service}.properties`

## Microservices Architecture

```
API Gateway (Port 8080)
├── Auth Service (Port 8081)
├── User Service (Port 8082)
├── Family Service (Port 8083)
├── Media Service (Port 8084)
├── AI Service (Port 8085)
├── Notification Service (Port 8086)
├── Call Service (Port 8087)
└── (More services as needed)
```

## API Gateway Setup

The API Gateway routes all requests to appropriate microservices. To start the gateway:

```bash
cd backend/api-gateway
mvn spring-boot:run
```

Access API through gateway: http://localhost:8080/api/

## Common Development Tasks

### Add a New Entity

1. Create entity class in `backend/common/src/main/java/com/familybridge/common/entity/`
2. Extend `BaseEntity` for automatic audit fields
3. Create repository interface in `backend/common/src/main/java/com/familybridge/common/repository/`
4. Create Flyway migration for the new table
5. Create service class in appropriate microservice

### Create a New Microservice

1. Create new module in `backend/` with pom.xml (copy from existing service)
2. Create main application class
3. Create service, controller, and DTO classes
4. Update parent POM to include new module
5. Create application-{service}.properties file
6. Register service with API Gateway

### Run Integration Tests

```bash
# Using TestContainers (requires Docker)
mvn integration-test
```

## Debugging

### Enable Debug Mode

```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=5005"
```

Then connect your IDE debugger to `localhost:5005`.

### View Service Logs

```bash
docker logs familybridge-postgres
docker logs familybridge-redis
docker logs familybridge-rabbitmq
```

### Check Service Health

Each service exposes a health endpoint:
```bash
curl http://localhost:8081/api/auth/health
```

## Troubleshooting

### Database Connection Issues

1. Verify PostgreSQL is running: `docker ps | grep postgres`
2. Check database credentials in application.properties
3. Verify database exists: `docker exec -it familybridge-postgres psql -l`

### Build Failures

1. Clear Maven cache: `mvn clean -DmultiModuleProjectDirectory=backend`
2. Force dependency update: `mvn -U clean install`
3. Check Java version: `java -version` (should be 21+)

### Port Conflicts

If ports are already in use, modify:
- `server.port` in application-{service}.properties
- Service port numbers in docker-compose.yml

## IDE Setup

### VS Code

1. Install extensions:
   - Extension Pack for Java
   - Spring Boot Extension Pack
   - Maven for Java

2. Create `.vscode/launch.json`:
```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Spring Boot App",
            "request": "launch",
            "cwd": "${workspaceFolder}/backend",
            "mainClass": "com.familybridge.authservice.AuthServiceApplication",
            "projectName": "auth-service",
            "args": "",
            "console": "integratedTerminal"
        }
    ]
}
```

### IntelliJ IDEA

1. Open project: `File > Open > select backend/pom.xml`
2. IntelliJ automatically recognizes multi-module Maven project
3. Configure run configurations for each service

## Performance Optimization

- Enable query logging to identify slow queries
- Use Flyway for schema versioning
- Implement caching via Redis
- Use connection pooling (HikariCP configured automatically)
- Batch operations where possible

## Next Steps

1. **Start the API Gateway** to route all requests
2. **Test API endpoints** using Swagger UI or Postman
3. **Develop microservices** one by one
4. **Setup CI/CD pipeline** with GitHub Actions
5. **Deploy to cloud** (AWS ECS, Azure AKS, or GKE)

## Support & Documentation

- API Documentation: See Swagger UI at each service
- Database Schema: See `backend/database/src/main/resources/db/migration/`
- Architecture Diagrams: See project README.md
- Issue Tracking: GitHub Issues

## License

FamilyBridge © 2024. All rights reserved.
