# FamilyBridge AI

Connecting generations through AI - A platform that helps elderly grandparents stay emotionally connected with their families through shared photos, videos, and an intelligent AI assistant.

**Version**: 1.0 | **Last Updated**: June 2, 2026

## Project Overview

FamilyBridge AI is a comprehensive multi-platform application consisting of:
- **Mobile**: Flutter (iOS & Android) with voice-first UI optimized for elderly users
- **Web**: React + Next.js for family management and media uploads
- **Backend**: Java 21 + Spring Boot 3.x microservices architecture
- **AI**: Retrieval-Augmented Generation (RAG) powered family assistant
- **Infrastructure**: Kubernetes-ready Docker deployment

## Quick Start

### Prerequisites
- Java 21+
- Docker & Docker Compose
- PostgreSQL 16
- Node.js 18+ (for web frontend)
- Flutter 3.x (for mobile)

### Environment Setup

```bash
# Clone and navigate to project
cd "/Users/miu/Desktop/PROJECTS/FamilyBridge AI"

# Create .env file
cp .env.example .env

# Start infrastructure (PostgreSQL, Redis, etc.)
docker-compose -f docker-compose.yml up -d

# Build backend services
./mvnw clean install

# Start all microservices
./mvnw spring-boot:run
```

## Project Structure

```
FamilyBridge AI/
├── backend/                       # Java/Spring Boot microservices
│   ├── pom.xml                   # Parent POM
│   ├── auth-service/             # Authentication & Authorization
│   ├── user-service/             # User profiles & settings
│   ├── family-service/           # Family group management
│   ├── media-service/            # Photo/video upload & management
│   ├── ai-service/               # AI capabilities (RAG, face recognition)
│   ├── notification-service/     # Push notifications & digests
│   ├── call-service/             # In-app calling & AI call assistant
│   ├── api-gateway/              # API Gateway (Spring Cloud Gateway)
│   ├── common/                   # Shared utilities & configs
│   └── database/                 # Database migrations (Flyway)
├── frontend/
│   ├── mobile/                   # Flutter mobile app
│   └── web/                      # React + Next.js web app
├── infrastructure/
│   ├── docker-compose.yml        # Local development environment
│   ├── kubernetes/               # K8s manifests for production
│   └── terraform/                # Infrastructure-as-code
├── docs/
│   ├── PRD.pdf                   # Product Requirements Document
│   ├── SSD.pdf                   # Software Specification Document
│   └── API.md                    # API Documentation
└── scripts/                       # Utility scripts

```

## Core Features

### FG-1: Account & Identity Management
- Email/password registration & login
- Social login (Google, Apple)
- Profile management
- Password reset flow

### FG-2: Family & Member Management
- Create family groups
- Invite members via Email/SMS/QR Code
- Role-based access (Elder/Parent/Child)
- Permission management

### FG-3: Media Upload & Management
- Photo & video upload (JPG, PNG, HEIC, MP4, MOV)
- Auto-organization by date/event
- Caption & annotation
- Batch operations

### FG-4: Family Timeline & Activity Feed
- Real-time unified feed
- Filter by member/date/event
- Emoji reactions

### FG-5: AI Content Intelligence
- Face recognition & auto-tagging
- Natural language search
- AI family chat with RAG
- Photo organization by person

### FG-6: AI Summaries & Notifications
- Daily/weekly/monthly summaries
- Push notifications
- Event reminders

### FG-7: Voice Assistant
- Voice-first interface for elderly users
- Full navigation by voice
- Text-to-speech responses

### FG-8: AI Storytelling
- Auto-narrated photo albums
- Playable as audio or text
- Family-shareable stories

### FG-9: AI Family Call Assistant
- In-app calling
- AI call interception when unavailable
- Voice-to-text transcription
- Call summaries

### FG-10: Family Concierge
- Schedule awareness
- Best time to connect suggestions
- Event management

### FG-11: AI Avatar (Optional)
- Personalized AI avatars
- Ethical AI transparency

## Non-Functional Requirements

### Performance
| Requirement | Target |
|-------------|--------|
| API Response Time (p95) | < 500ms |
| AI Chat Response | < 3 seconds |
| Photo Upload | < 5 seconds |
| Video Upload | < 30 seconds |
| App Cold Start | < 2 seconds |

### Scalability
- 100,000 concurrent active users
- 1,000,000 photos + 100,000 videos storage
- Horizontal scaling on stateless services
- CDN-backed media delivery

### Security
- JWT with Refresh Token rotation (15 min expiry)
- AES-256 encryption at rest
- TLS 1.3 for all communications
- GDPR compliant with right to erasure
- Family data scoped to authorized members only

### Availability
- 99.9% SLA for core services
- Database read replicas
- Multi-region CDN

### Accessibility
- WCAG 2.1 AA compliance
- Voice navigation for all core flows
- Minimum 18px font on mobile
- High-contrast mode

## Technology Stack

| Layer | Technology |
|-------|-----------|
| Mobile | Flutter 3.x (Dart) |
| Web Frontend | React 18 + Next.js 14 + TypeScript |
| Backend | Java 21 + Spring Boot 3.x |
| API Gateway | Spring Cloud Gateway / Kong |
| Database | PostgreSQL 16 |
| Cache | Redis 7 |
| Vector DB | Pinecone / pgvector |
| Message Queue | RabbitMQ / Kafka |
| Storage | Amazon S3 / MinIO |
| CDN | CloudFront |
| AI/LLM | Anthropic Claude API |
| Face Recognition | AWS Rekognition / DeepFace |
| Speech-to-Text | Whisper / Google STT |
| Notifications | Firebase Cloud Messaging |
| Container | Docker + Kubernetes |
| CI/CD | GitHub Actions |
| Observability | Prometheus + Grafana + Jaeger + ELK |

## Microservices Overview

### Auth Service
- User registration & login
- JWT token management
- OAuth2 social login (Google, Apple)
- Token refresh & validation

### User Service
- User profile CRUD
- Role management
- Avatar storage
- Account settings

### Family Service
- Family group creation
- Member management
- Invitation lifecycle
- Permission handling

### Media Service
- File upload/download
- Format validation
- CDN integration
- Album management

### AI Service
- Face recognition
- Auto-tagging
- RAG-powered chat
- Summary generation
- Story narration
- Avatar generation

### Notification Service
- Push notification delivery (FCM)
- Email digests
- In-app notifications
- Scheduling

### Call Service
- WebRTC call management
- AI call interception
- Speech-to-text transcription
- Summary generation

### API Gateway
- JWT validation
- Rate limiting
- Request routing
- Load balancing
- Circuit breaking

## Database Schema

Core entities:
- `users` - All registered users
- `families` - Family groups
- `family_members` - Membership records (join table with roles)
- `media` - Photos & videos
- `albums` - Media collections
- `face_tags` - AI-generated face identifications
- `calls` - In-app call records
- `call_transcripts` - Call transcriptions & summaries
- `ai_summaries` - Generated daily/weekly summaries
- `invitations` - Member invitations
- `events` - Family calendar events
- `notifications` - System notifications

See `/backend/database/schema.sql` for full DDL.

## API Documentation

Full API documentation available at:
- OpenAPI/Swagger: `http://localhost:4040/api/docs`
- Postman Collection: `/docs/FamilyBridge-API.postman_collection.json`

## Success KPIs

| Metric | Target |
|--------|--------|
| Daily Active Users (DAU) | ≥ 40% |
| Weekly Engagement | ≥ 70% |
| Family Content Activity | ≥ 20 photos/month |
| AI Feature Adoption | ≥ 50% |
| Voice Feature Adoption | ≥ 30% (elderly) |
| 6-Month Retention | ≥ 60% |
| NPS Score | ≥ 50 |

## Contributing

See `CONTRIBUTING.md` for development guidelines, coding standards, and pull request process.

## License

Proprietary - FamilyBridge AI

## Support

For issues, questions, or suggestions:
- GitHub Issues: [FamilyBridge-AI/issues]
- Email: support@familybridge.ai

---

**Mission**: Helping grandparents always feel close to their family, no matter the distance.
