# VSBEC IT Vault — Java Spring Boot 3 Backend

This directory (`backend-java/`) contains the Spring Boot 3 backend migration of **VSBEC IT Vault** (formerly IT Task Manager), built alongside the existing Node.js/Express backend (`server.ts`) so the original app remains available as a rollback option.

## Architecture

Package: `com.vsbec.itvault`

- `config` — Spring Security, CORS, BCrypt PasswordEncoder
- `security` — `JwtTokenProvider`, `JwtAuthenticationFilter`
- `entity` — JPA entities matching `db/schema.sql` (`departments`, `classes`, `users`, `tasks`, `task_submissions`, `submission_reviews`)
- `repository` — Spring Data JPA repositories
- `service` — `AuthService`, `SubmissionWorkflowService`
- `integration` — `TelegramService`, `Judge0Service`
- `controller` — REST controllers (`AuthController`, `AcademicController`, `TaskController`, `SubmissionController`, `HealthAndStatsController`)
- `exception` — Centralized `GlobalExceptionHandler`

## Approval Workflow

Enforced server-side in `SubmissionWorkflowService`:

`Student (SUBMITTED)` → `Student Coordinator (COORDINATOR_APPROVED)` → `Class Advisor (ADVISOR_APPROVED)` → `HOD (VERIFIED)`

Any authorized reviewer may reject a submission with a required reason, capturing an immutable snapshot in `submission_reviews`.

## Environment Variables

| Variable | Description |
|---|---|
| `DATABASE_URL` | PostgreSQL JDBC URL (e.g. `jdbc:postgresql://localhost:5432/it_taskmanager`) |
| `DATABASE_USERNAME` | PostgreSQL username |
| `DATABASE_PASSWORD` | PostgreSQL password |
| `JWT_SECRET` | Secret key (minimum 32 bytes; use 64+ random chars in production) |
| `CORS_ALLOWED_ORIGINS` | Comma-separated allowed frontend origins |
| `TELEGRAM_BOT_TOKEN` | Telegram Bot API token (optional; non-fatal if unset) |
| `TELEGRAM_GROUP_CHAT_ID` | Default Telegram group chat ID |
| `JUDGE0_BASE_URL` | Judge0 API base URL |
| `JUDGE0_API_KEY` | Judge0 RapidAPI key (optional) |
| `FLYWAY_ENABLED` | Set to `true` to enable Flyway baseline migrations |

## Running Locally

Requires **Java 17+** (Java 21 recommended) and **Maven 3.9+**.

```bash
cd backend-java
mvn test
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Run the React frontend (proxies `/api` to `http://localhost:8080` by default):

```bash
npm run dev
```
