# School Attendance System

Modern Spring Boot + React/Vite stack for primary school attendance, grade-aware access, and automated detention
workflows.

## Overview

This repository contains a production-style reference implementation of a school attendance platform. The backend is
Spring Boot 3 with Flyway, JWT auth, and layered architecture. The frontend is a minimal React 19 + Vite dashboard that
consumes the REST API and demonstrates the core flows.

## Highlights

- JWT authentication with access and refresh tokens, plus session-scoped storage in the browser.
- Role-based access control with teacher-grade scoping and admin superpowers.
- Clean layering: controller → service → repository → domain with DTO mappers and validation.
- Automated seeding of realistic scholars, modules, attendance history, and detention eligibility.
- Observability via Spring Boot Actuator and Prometheus metrics; structured JSON logging.
- Docker Compose templates for one-command local stacks (backend, frontend, MySQL).

## Tech stack

The project uses a small, focused toolchain.

- Backend: Java 21, Spring Boot 3.2, Spring Security, JPA, Flyway, JWT (jjwt), Prometheus metrics.
- Frontend: React 19, Vite 8, React Router, Lucide icons, Framer Motion.
- Database: MySQL 8 (H2 for tests), Flyway migrations.
- Tooling: Maven, ESLint, Dockerfile + docker-compose templates.

## Architecture in plain words

Requests land on REST controllers, pass through services for business rules, and reach repositories for persistence. DTO
mappers keep HTTP payloads separate from domain objects. JWT middleware secures routes; teachers can only act within
their assigned grade. A startup runner seeds users, modules, scholars, recent attendance, and detentions so dashboards
have data on first boot. Actuator exposes health and Prometheus endpoints for monitoring.

## Prerequisites

Install the following before running locally:

- Java 21 and Maven 3.8+
- Node.js 18+ and npm
- MySQL 8 (or Docker if you prefer containers)
- Docker Desktop (optional, for Compose workflow)

## Configuration

Environment variables control secrets and connectivity. Copy `.env.example` and fill values that differ from defaults.

- `MYSQL_ROOT_PASSWORD`: MySQL root password when running via Compose.
- `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`: Database connection for the
  backend.
- `JWT_SECRET`: Base64-encoded signing key for access tokens.
- `CORS_ALLOWED_ORIGIN`: Allowed origin for the frontend (defaults to `http://localhost:5173`).

## Quick start (local dev)

Run backend and frontend separately for fast iteration.

1. Start MySQL and create database `school_attendance`.
2. In the repo root, export `JWT_SECRET` and `CORS_ALLOWED_ORIGIN` as needed, then run `mvn spring-boot:run`.
3. In `frontend/`, install deps with `npm install` and start the dev server with `npm run dev` (served on
   `http://localhost:5173`).
4. Log in with seeded users (see `SEEDER.md`) and explore `/dashboard` and `/scholars`.

## Quick start (Docker Compose)

The provided Compose file is disabled to avoid accidental runs. To use it:

1. Rename `docker-compose.disabled.yml` to `docker-compose.yml` and `Dockerfile.disabled` to `Dockerfile` (root and
   `frontend/`).
2. Set `MYSQL_ROOT_PASSWORD`, `JWT_SECRET`, and `CORS_ALLOWED_ORIGIN` in your shell or a `.env` file.
3. Run `docker compose up --build` to launch MySQL, the backend on port 8080, and the frontend on port 5173.

## How it works (Ralph-friendly)

- You sign up or log in and get two tokens: one for now and one for later (refresh).
- Every request carries the access token; if it expires, the refresh token swaps it for a new one.
- Teachers only see and mark the grade that matches their username (teacher1 → Grade 1, etc.).
- A startup helper preloads students, subjects, and five days of attendance so charts are never empty.
- The frontend talks to `/auth` and `/api/*` endpoints, shows a dashboard, and keeps your session in `sessionStorage`.

## API essentials

Use these endpoints for smoke testing.

- Auth: `POST /auth/register`, `POST /auth/login`, `POST /auth/refresh`, `POST /auth/logout`.
- Scholars: `GET /api/scholars/all`, `POST /api/scholars/create`, `PUT /api/scholars/update/{cemisNumber}`,
  `DELETE /api/scholars/delete/{cemisNumber}`.
- Attendance: `GET /api/attendances/date?date=YYYY-MM-DD`, `POST /api/attendances/mark`,
  `POST /api/attendances/batch-mark`, `DELETE /api/attendances/delete/{attendanceId}`.
- Modules: `GET /api/modules/all`, `POST /api/modules/create`, `GET /api/modules/read/{moduleCode}`,
  `DELETE /api/modules/delete/{moduleCode}`.
- Detentions: `POST /api/detentions/process/{cemisNumber}`.
- Ops: `GET /actuator/health`, `GET /actuator/prometheus`.

## Testing

- Backend: `mvn test` (uses H2 in-memory DB and Spring Security test helpers).
- Frontend: `npm run lint` (ESLint). Add tests alongside components as needed.

## Seeder reference

Startup seeding is enabled by default. See [SEEDER.md](./SEEDER.md) for seeded users, grades, and attendance
distribution.

## Project layout

A quick map to orient new contributors.

- Backend: `src/main/java/com/schoolattendance` (controllers, services, mappers, factories, strategies).
- Config: `src/main/resources/application.yml` and `application-prod.yml` for env-specific overrides.
- Frontend: `frontend/src` (React app), `frontend/vite.config.js` (dev proxy), `frontend/src/auth/tokenStore.js` (
  session storage auth).
- Build outputs (safe to delete): `target/`, `frontend/dist/`, `frontend/node_modules/`.

## Next steps

- Swap `sessionStorage` for HttpOnly cookies if you harden auth for production.
- Add frontend tests around protected routes and dashboard data fetching.
- Connect real analytics (Grafana) to the Prometheus endpoint for dashboards.
