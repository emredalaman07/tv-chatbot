# PaxAssist

Multi-turn AI hotel and flight search and two-phase booking application built as a modular monolith with Java 21, Spring Boot 3, Spring AI, PostgreSQL, Redis, and React.

## Overview

PaxAssist converts natural-language travel queries into structured hotel and flight searches integrated with the TourVisio API while keeping booking, passport, and payment inputs strictly outside the LLM context:

- **Conversational Search & Slot Filling (`ai`, `orchestrator`, `guard`, `validator`):** Extracts structured hotel and flight search slots across cities, IATA airports, dates, passenger counts, child ages, and baggage rules, backed by prompt-injection checks and date/location guards.
- **Hotel & Flight Integration (`hotel`, `flight`):** Queries TourVisio search and location-autocomplete endpoints, pairs outbound/return fares, caches repeated lookups in Redis, and provides `mock`/`demo` profiles for offline runs.
- **Two-Phase Booking (`reservation`):** Separates price/availability verification (`POST /api/v1/reservations/preview`) from final purchase (`POST /api/v1/reservations`), supporting authenticated users and guest lookup (`PNR + surname`), cancellation workflows, and orphaned-booking recovery.
- **Security, Rate Limiting & Admin (`auth`, `ratelimiter`, `admin`):** Spring Security JWT authentication with refresh-token rotation, Bucket4j distributed rate limiting over Redis, KVKK/GDPR PII log masking, and role-protected admin endpoints with multi-currency (`EUR`/`USD`/`TRY`) reporting.

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.5, Spring AI, Spring Security (JWT), Spring Data JPA, Flyway, PostgreSQL 16, Redis 7, Bucket4j, OpenAPI / Swagger UI
- **Frontend:** React 18, TypeScript, Vite, Redux Toolkit, TanStack Query, Tailwind CSS
- **Testing & CI:** JUnit 5, Mockito, MockMvc, Testcontainers (PostgreSQL & Redis), Gatling, Vitest, MSW, Docker Compose, GitHub Actions

## Project Structure

```text
tv-chatbot/
├── backend/            # Spring Boot modular monolith (Java 21, Maven)
├── frontend/           # React + TypeScript client (Vite)
├── docs/               # Architecture, branching, and workflow documentation
├── postman/            # API collections for manual testing
├── docker-compose.yml  # PostgreSQL, Redis, Ollama, and backend services
└── mvnw / mvnw.cmd     # Maven Wrapper
```

## Getting Started

### 1. Run with Docker Compose

1. Copy `.env.example` to `.env` and fill in the required environment variables (or set `SPRING_PROFILES_ACTIVE=dev,mock-ai` to run without external LLM/TourVisio credentials).
2. Start the stack:
   ```bash
   docker compose up --build
   ```
3. Endpoints:
   - Backend API: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui/index.html`

### 2. Local Development (Without Full Docker Stack)

#### Backend
Start PostgreSQL and Redis via Docker, then run the Spring Boot app with the Maven Wrapper:
```bash
docker compose up -d postgres redis
./mvnw -f backend/pom.xml spring-boot:run
```

#### Frontend
By default, `.env.example` enables Mock Service Worker (`VITE_ENABLE_MSW=true`) so the UI can run standalone or against `http://localhost:8080`:
```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```
The dev server runs at `http://localhost:5173` (set `VITE_ENABLE_MSW=false` and `VITE_API_BASE_URL=http://localhost:8080` in `frontend/.env` to connect to the live backend).

## Running Tests

- **Backend (JUnit 5, Mockito, MockMvc, Testcontainers):**
  ```bash
  ./mvnw -f backend/pom.xml test
  ```
- **Frontend (Vitest + React Testing Library + MSW):**
  ```bash
  cd frontend && npm test
  ```

## Security Notes

- Never commit API keys, JWT secrets, or provider credentials to version control.
- All TourVisio and LLM provider calls go through the backend; the browser never calls external providers directly.
- Sensitive user, passport, and payment fields are excluded from LLM prompts and masked in application logs.
