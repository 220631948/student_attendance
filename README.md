# School Attendance System

A production-ready Spring Boot 3 based School Attendance Management System designed with **SOLID principles**, **Clean Architecture**, and **Design Patterns**.

## 🏗️ Architecture & Design

This project follows a strict **Layered Architecture**:
`Controller → Service Interface → Service Implementation → Repository → Domain`

### Design Patterns Applied
- **Builder Pattern**: Used for all domain entities and DTOs to ensure mandatory attribute validation and flexible construction.
- **Factory Pattern**: Centralized, validated entity creation (e.g., `UserFactory`, `ScholarFactory`).
- **Strategy Pattern**: Used for interchangeable attendance calculation algorithms (e.g., `AttendanceStrategy`).
- **Facade Pattern**: Used for complex logic like automated detention management (`DetentionFacade`).
- **Repository Pattern**: Abstracts data access using Spring Data JPA.
- **Chain of Responsibility**: Implemented via Spring Security's `SecurityFilterChain`.
- **DTO/Mapper Pattern**: Strict separation between the web layer and the domain layer.

### SOLID Implementation
- **SRP**: Each class has exactly one reason to change (e.g., `JwtService` only handles token lifecycle).
- **OCP**: System is open for extension via interfaces and polymorphism but closed for modification.
- **LSP**: All implementations are interchangeable with their interfaces (e.g., `ScholarServiceImpl` for `ScholarService`).
- **ISP**: Small, purpose-specific interfaces are used throughout the project.
- **DIP**: High-level modules depend on abstractions. **Constructor Injection** is used exclusively.

---

## 🚀 Features
- **Stateless JWT Authentication**: Secure, stateless login and registration.
- **Server-Stored Refresh Tokens**: Revocable, rotating refresh tokens for enhanced security.
- **Method-Level RBAC**: Fine-grained access control using `@PreAuthorize` on service methods.
- **Automated Detention Management**: Automatic detention assignment based on attendance records.
- **Flyway Migrations**: Versioned database schema management.
- **Dockerized**: Easy deployment with multi-stage Docker builds and Docker Compose.
- **Observability**: Spring Boot Actuator and Prometheus integration.
- **JSON Logging**: Structured logging for production environments.

---

## 🛠️ Getting Started

### Prerequisites
- **Java JDK 21**
- **Apache Maven 3.8+**
- **Node.js 18+** (for frontend development)
- **Docker & Docker Compose**
- **MySQL 8.0** (if running locally without Docker)

### Required Environment Variables
Ensure the following environment variables are set before running the application:

| Variable | Description | Example |
| :--- | :--- | :--- |
| `MYSQL_ROOT_PASSWORD` | Password for the MySQL root user | `password` |
| `APP_JWT_SECRET` | Base64-encoded secret for JWT signing | `openssl rand -base64 64` |
| `APP_CORS_ALLOWED_ORIGIN` | Allowed origin for CORS | `http://localhost:5173` |

### Generation of APP_JWT_SECRET
To generate a secure 512-bit secret for production:
```bash
openssl rand -base64 64
```

---

## 🏗️ Build & Run

### Docker Compose (Recommended)
1. Copy `.env.example` to `.env` and fill in the values.
2. Run the system:
```bash
docker compose up --build
```
This will start:
- **Backend** (Spring Boot) on `http://localhost:8080`
- **Frontend** (React + Nginx) on `http://localhost:5173`
- **Database** (MySQL) on `http://localhost:3306`

### Local Development

#### Backend
1. **Database**: Ensure MySQL is running and create the `school_attendance` database.
2. **Build & Run**:
```bash
export APP_JWT_SECRET=your_secret_here
mvn spring-boot:run
```

#### Frontend
1. **Install Dependencies**:
```bash
cd frontend
npm install
```
2. **Run Dev Server**:
```bash
npm run dev
```
The frontend is pre-configured with a Vite proxy to forward `/auth` and `/api` requests to the backend on port 8080.

### Run Tests
```bash
mvn test
```

---

## 📋 Database Seeder
The project includes an automatic database seeder for development and testing. See [SEEDER.md](./SEEDER.md) for detailed credentials and data distribution information.

---

## 📊 Observability & Monitoring
- **Health Check**: `GET /actuator/health`
- **Prometheus Metrics**: `GET /actuator/prometheus`
- **Logging**:
  - `dev` profile: Human-readable console logs.
  - `prod` profile: Structured JSON logs via Logstash encoder.

---

## 🛡️ Security & RBAC
| Role | Permissions |
| :--- | :--- |
| **ADMIN** | Full access to Scholars, Attendance, and Detention management. |
| **TEACHER** | View Scholars, View/Mark Attendance. Cannot delete Scholars or Attendance records. |

Endpoints are secured by default. Unauthorized requests (missing or invalid JWT) return a consistent `401 Unauthorized` JSON envelope.

---

## 🧪 Error Response Envelope
All API errors return a consistent JSON structure:
```json
{
  "timestamp": "2026-03-18T10:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/scholars/create",
  "fieldErrors": [
    { "field": "email", "message": "invalid email format" }
  ]
}
```
